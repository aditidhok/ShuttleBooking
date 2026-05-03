package com.adix.ShuttleBooking.exception;

public class SeatsNotAvailableException extends RuntimeException{
    public SeatsNotAvailableException(String message){
        super(message);
    }
}
