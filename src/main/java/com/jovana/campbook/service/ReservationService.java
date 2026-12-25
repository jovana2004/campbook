package com.jovana.campbook.service;

import com.jovana.campbook.entity.Campsite;
import com.jovana.campbook.entity.Guest;
import com.jovana.campbook.entity.Reservation;
import com.jovana.campbook.entity.ReservationStatus;
import com.jovana.campbook.exception.InvalidReservationException;
import com.jovana.campbook.exception.ReservationConflictException;
import com.jovana.campbook.exception.ResourceNotFoundException;
import com.jovana.campbook.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final GuestService guestService;
    private final CampsiteService campsiteService;

    public ReservationService(ReservationRepository reservationRepository, GuestService guestService, CampsiteService campsiteService) {
        this.reservationRepository = reservationRepository;
        this.guestService = guestService;
        this.campsiteService = campsiteService;
    }

    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    public Reservation findById(Long id) {
        return reservationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Reservation with " + id + " not found"));
    }

    public List<Reservation> findByGuest(Long guestId) {
        guestService.findById(guestId);
        return reservationRepository.findByGuestId(guestId);
    }

    @Transactional
    public Reservation create(Long guestId, Long campsiteId, LocalDate checkIn, LocalDate checkOut, Integer numberOfGuests) {
        if (!checkOut.isAfter(checkIn)) {
            throw new InvalidReservationException("Check-out must be after check-in date");
        }
        Guest guest = guestService.findById(guestId);
        Campsite campsite = campsiteService.findById(campsiteId);
        if (!campsite.isActive()) {
            throw new InvalidReservationException("Campsite" + campsite.getName() + "is not available");

        }
        if (numberOfGuests > campsite.getCapacity()) {
            throw new InvalidReservationException("Campsite " + campsite.getName() + " allows at most " + campsite.getCapacity() + "guests");
        }
        if (reservationRepository.existsOverlapping(campsiteId, checkIn, checkOut)) {
            throw new ReservationConflictException(("Campsite " + campsite.getName() + " is already booked for the selected dates"));

        }
        Reservation reservation = new Reservation(guest, campsite, checkIn, checkOut, numberOfGuests);
        reservation.setTotalPrice(calculatePrice(campsite, checkIn, checkOut));
        return reservationRepository.save(reservation);
    }

    @Transactional
    public Reservation checkIn(Long id) {
        Reservation reservation = findById(id);
        if (reservation.getStatus() != ReservationStatus.CONFIRMED) {
            throw new InvalidReservationException("Only confirmed reservation can be checked in");

        }
        reservation.setStatus(ReservationStatus.CHECKED_IN);
        return reservationRepository.save(reservation);
    }

    @Transactional
    public Reservation checkOut(Long id) {
        Reservation reservation = findById(id);
        if (reservation.getStatus() != ReservationStatus.CHECKED_IN) {
            throw new InvalidReservationException("Only check-in reservation can be checked out");
        }
        reservation.setStatus(ReservationStatus.CHECKED_OUT);
        return reservationRepository.save(reservation);
    }

    @Transactional
    public Reservation cancel(Long id) {
        Reservation reservation = findById(id);
        if (reservation.getStatus() != ReservationStatus.CONFIRMED) {
            throw new InvalidReservationException("Only confirmed reservation can be cancelled");
        }
        reservation.setStatus(ReservationStatus.CANCELLED);
        return reservationRepository.save(reservation);
    }

    private BigDecimal calculatePrice(Campsite campsite, LocalDate checkIn, LocalDate checkOut) {
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        return campsite.getPricePerNight().multiply(BigDecimal.valueOf(nights));
    }


}
