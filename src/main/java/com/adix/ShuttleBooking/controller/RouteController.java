package com.adix.ShuttleBooking.controller;

import com.adix.ShuttleBooking.model.Route;
import com.adix.ShuttleBooking.repository.IRouteRepo;
import com.adix.ShuttleBooking.server.IRouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RouteController {

    @Autowired
    private IRouteService service;

    @PostMapping("/createRoute")
    Long createRoute(@RequestBody Route r) {
        return service.createRoute(r);
    }

    @PutMapping("/updateRoute")
    String updateRoute(@RequestBody Route r){
        return service.updateRoute(r);
    }

    @DeleteMapping("/deleteRoute")
    String delete(@RequestBody Long id){
        return service.deleteRoute(id);
    }

    @GetMapping("/getAllRoutes")
    List<Route> getRoutes(){
        return service.getAllRoutes();
    }

    @GetMapping("/getRouteById")
    Route getById(@RequestBody Long id){
        return service.getRoute(id);
    }




}
