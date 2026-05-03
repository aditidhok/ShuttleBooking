package com.adix.ShuttleBooking.repository;

import com.adix.ShuttleBooking.model.Booking;
import com.adix.ShuttleBooking.model.Ride;
import com.adix.ShuttleBooking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBookingRepo extends JpaRepository<Booking, Long> {
    boolean existsByUserAndRide(User user, Ride ride);
}
