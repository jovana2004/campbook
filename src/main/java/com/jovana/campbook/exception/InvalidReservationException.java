package com.jovana.campbook.exception;

public class InvalidReservationException extends RuntimeException{
    public InvalidReservationException(String message){
        super(message);
    }
}
