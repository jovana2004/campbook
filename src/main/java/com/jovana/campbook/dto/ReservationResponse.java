package com.jovana.campbook.dto;

import com.jovana.campbook.entity.Reservation;
import com.jovana.campbook.entity.ReservationStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservationResponse (
    Long id,
    Long guestId,
    String guestName,
    Long campsiteId,
    String campsiteName,
    LocalDate checkInDate,
    LocalDate checkOutDate,
    Integer numberOfGuests,
    BigDecimal totalPrice,
    ReservationStatus status
){
    public static ReservationResponse from(Reservation reservation){
        return new ReservationResponse(
                reservation.getId(),
                reservation.getGuest().getId(),
                reservation.getGuest().getFirstName()+" "+reservation.getGuest().getLastName(),
                reservation.getCampsite().getId(),
                reservation.getCampsite().getName(),
                reservation.getCheckInDate(),
                reservation.getCheckOutDate(),
                reservation.getNumberOfGuests(),
                reservation.getTotalPrice(),
                reservation.getStatus()
        );
    }
}
