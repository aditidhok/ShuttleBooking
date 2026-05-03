package com.adix.ShuttleBooking.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RideNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleRideNotFound(RideNotFoundException ex){
        ErrorResponse er =new ErrorResponse(ex.getMessage(),404, LocalDateTime.now());
        return new ResponseEntity<>(er, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> userNotFoundEx(UserNotFoundException e){
        ErrorResponse er=new ErrorResponse(e.getMessage(),404,LocalDateTime.now());
        return new ResponseEntity<>(er,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(SeatsNotAvailableException.class)
    public ResponseEntity<ErrorResponse> seatNotFound(SeatsNotAvailableException e){
        ErrorResponse er=new ErrorResponse(e.getMessage(),409,LocalDateTime.now());
        return new ResponseEntity<>(er,HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(DuplicateBookingException.class)
    public ResponseEntity<ErrorResponse> dupliBookingEx(DuplicateBookingException er){
        ErrorResponse e=new ErrorResponse(er.getMessage(),409,LocalDateTime.now());
        return new ResponseEntity<>(e,HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception er){
        ErrorResponse e=new ErrorResponse("Something went wrong",500,LocalDateTime.now());
        return new ResponseEntity<>(e,HttpStatus.INTERNAL_SERVER_ERROR);
    }







}
