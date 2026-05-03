package com.adix.ShuttleBooking.server;

import com.adix.ShuttleBooking.model.Ride;

import java.util.List;

public interface IRideService {
    Long createRide(Ride ride);
    String updateRide(Ride ride);
    String deleteRide(Long id);
    Ride getRide(Long id);
    List<Ride> getAllRides();

}

