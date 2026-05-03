package com.adix.ShuttleBooking.server;

import com.adix.ShuttleBooking.model.Booking;

import java.util.List;

public interface IBookingService {
    Long bookRide(Booking book);
    List<Booking> fetchAllBookings();
    String cancelBooking(Long id);
    Booking getBookingById(Long id);
}
