package com.adix.ShuttleBooking.repository;

import com.adix.ShuttleBooking.model.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRideRepo extends JpaRepository<Ride, Long> {
}
