package com.jovana.campbook.controller;

import com.jovana.campbook.dto.ReservationRequest;
import com.jovana.campbook.dto.ReservationResponse;
import com.jovana.campbook.entity.Reservation;
import com.jovana.campbook.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }
    @GetMapping
    public List<ReservationResponse>getAll(@RequestParam(required = false)Long guestId){
        List<Reservation> reservations=(guestId==null)?reservationService.findAll():reservationService.findByGuest(guestId);
        return reservations.stream().map(ReservationResponse::from).toList();
    }
    @GetMapping("/{id}")
    public ReservationResponse getById(@PathVariable Long id){
        return ReservationResponse.from(reservationService.findById(id));
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationResponse create(@Valid @RequestBody ReservationRequest request){
        Reservation reservation=reservationService.create(
                request.guestId(),
                request.campsiteId(),
                request.checkInDate(),
                request.checkOutDate(),
                request.numberOfGuests()
        );
        return ReservationResponse.from(reservation);
    }
    @PatchMapping("/{id}/check-in")
    public ReservationResponse checkIn(@PathVariable Long id){
        return ReservationResponse.from(reservationService.checkIn(id));
    }
    @PatchMapping("/{id}/check-out")
    public ReservationResponse checkOut(@PathVariable Long id){
        return ReservationResponse.from(reservationService.checkOut(id));
    }
    @PatchMapping("/{id}/cancel")
    public ReservationResponse cancel(@PathVariable Long id){
        return ReservationResponse.from(reservationService.cancel(id));
    }
}
