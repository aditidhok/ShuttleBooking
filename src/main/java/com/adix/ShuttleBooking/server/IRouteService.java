package com.adix.ShuttleBooking.server;

import com.adix.ShuttleBooking.model.Route;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface IRouteService {
   Long createRoute(Route r);
   String updateRoute(Route r);
   String deleteRoute(Long id);
   Route getRoute(Long id);
   List<Route> getAllRoutes();


}
