package com.adix.ShuttleBooking.server;

import com.adix.ShuttleBooking.model.Route;
import com.adix.ShuttleBooking.repository.IRouteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class RouteServiceImpl implements IRouteService{
    @Autowired
    public IRouteRepo repo;

    public Long createRoute(Route r) {
        return repo.save(r).getId();
    }

    @Override
    public String updateRoute(Route r) {
        if(repo.findById(r.getId()).isPresent()){
            repo.save(r);
            return "Saved successfully";
        }
        repo.save(r);
        return "Route not found but created";
    }

    @Override
    public String deleteRoute(Long id) {
        repo.deleteById(id);
        return "deleted route";
    }

    @Override
    public Route getRoute(Long id) {
        Optional<Route> optional = repo.findById(id);
           return optional.orElseThrow(()->new RuntimeException("Route not found"));
       }


    @Override
    public List<Route> getAllRoutes() {
        return repo.findAll();
    }
}
