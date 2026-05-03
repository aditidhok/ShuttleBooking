package com.adix.ShuttleBooking.repository;

import com.adix.ShuttleBooking.model.Route;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRouteRepo extends JpaRepository<Route, Long> {
}
