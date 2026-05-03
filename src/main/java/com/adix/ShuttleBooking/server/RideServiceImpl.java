package com.adix.ShuttleBooking.server;

import com.adix.ShuttleBooking.model.Ride;
import com.adix.ShuttleBooking.model.RideStatus;
import com.adix.ShuttleBooking.repository.IRideRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RideServiceImpl implements IRideService{

    @Autowired
    private IRideRepo repo;
    @Override
    public Long createRide(Ride ride) {
        ride.setStatus(RideStatus.SCHEDULED);
        return repo.save(ride).getRideId();
    }

    @Override
    public String updateRide(Ride ride) {
       if( repo.findById(ride.getRideId()).isPresent()){
            repo.save(ride);
            return "Ride updated successfully";
        }else {
            repo.save(ride);
            return "New ride created for given details";
       }
    }

    @Override
    public String deleteRide(Long id) {
        if(repo.findById(id).isPresent()) {
            repo.deleteById(id);
            return "Ride deleted successfully";
        }
        return "Ride not found with id "+id;
    }

    @Override
    public Ride getRide(Long id) {
        return repo.findById(id).orElseThrow(()->new RuntimeException("Ride not found"));
    }

    @Override
    public List<Ride> getAllRides() {
        return repo.findAll();
    }
}
