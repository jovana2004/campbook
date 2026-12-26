package com.jovana.campbook.service;

import com.jovana.campbook.entity.*;
import com.jovana.campbook.exception.InvalidReservationException;
import com.jovana.campbook.exception.ReservationConflictException;
import com.jovana.campbook.repository.ReservationRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
 class ReservationServiceTest {
    @Mock
    private ReservationRepository reservationRepository;
    @Mock
    private GuestService guestService;
    @Mock
    private CampsiteService campsiteService;
    @InjectMocks
    private ReservationService reservationService;
    private Guest guest;
    private Campsite campsite;
    private final LocalDate checkIn=LocalDate.of(2027,7,10);
    private final LocalDate checkOut=LocalDate.of(2027,7,15);
    @BeforeEach
    void setUp(){
        guest = new Guest("Anna", "Müller", "anna@example.com", null, "Germany");
        guest.setId(1L);

        campsite = new Campsite("A12", CampsiteType.TENT, new BigDecimal("25.00"), 4);
        campsite.setId(1L);
    }
    @Test
    void create_validReservation_calculatesPriceAndSaves(){
        //given
        when(guestService.findById(1L)).thenReturn(guest);
        when(campsiteService.findById(1L)).thenReturn(campsite);
        when(reservationRepository.existsOverlapping(1L,checkIn,checkOut)).thenReturn(false);
        when(reservationRepository.save(any(Reservation.class))).thenAnswer(invocation->invocation.getArgument(0));
        Reservation result=reservationService.create(1L,1L,checkIn,checkOut,2);
        assertThat(result.getTotalPrice()).isEqualByComparingTo("125.00");
        assertThat(result.getStatus()).isEqualTo(ReservationStatus.CONFIRMED);
        assertThat(result.getGuest()).isEqualTo(guest);
        verify(reservationRepository).save(any(Reservation.class));
    }
    @Test
    void create_checkOutBeforeCheckIn_throwsInvalidReservation() {
        assertThatThrownBy(() -> reservationService.create(1L, 1L, checkOut, checkIn, 2))
                .isInstanceOf(InvalidReservationException.class)
                .hasMessageContaining("Check-out");

        verify(reservationRepository, never()).save(any());
    }

    @Test
    void create_tooManyGuests_throwsInvalidReservation() {
        when(guestService.findById(1L)).thenReturn(guest);
        when(campsiteService.findById(1L)).thenReturn(campsite);

        assertThatThrownBy(() -> reservationService.create(1L, 1L, checkIn, checkOut, 10))
                .isInstanceOf(InvalidReservationException.class)
                .hasMessageContaining("at most 4");

        verify(reservationRepository, never()).save(any());
    }
    @Test
    void create_overlappingDates_throwsConflict() {
        when(guestService.findById(1L)).thenReturn(guest);
        when(campsiteService.findById(1L)).thenReturn(campsite);
        when(reservationRepository.existsOverlapping(1L, checkIn, checkOut)).thenReturn(true);

        assertThatThrownBy(() -> reservationService.create(1L, 1L, checkIn, checkOut, 2))
                .isInstanceOf(ReservationConflictException.class);

        verify(reservationRepository, never()).save(any());
    }

    @Test
    void checkIn_confirmedReservation_changesStatusToCheckedIn() {
        Reservation reservation = new Reservation(guest, campsite, checkIn, checkOut, 2);
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));
        when(reservationRepository.save(reservation)).thenReturn(reservation);

        Reservation result = reservationService.checkIn(1L);

        assertThat(result.getStatus()).isEqualTo(ReservationStatus.CHECKED_IN);
    }
    @Test
    void cancel_checkedInReservation_throwsInvalidReservation() {
        Reservation reservation = new Reservation(guest, campsite, checkIn, checkOut, 2);
        reservation.setStatus(ReservationStatus.CHECKED_IN);
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));

        assertThatThrownBy(() -> reservationService.cancel(1L))
                .isInstanceOf(InvalidReservationException.class);

        assertThat(reservation.getStatus()).isEqualTo(ReservationStatus.CHECKED_IN);
    }

}
