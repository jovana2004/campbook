package com.jovana.campbook.exception;

public class ReservationConflictException extends RuntimeException{
    public ReservationConflictException(String message){
        super(message);
    }
}
