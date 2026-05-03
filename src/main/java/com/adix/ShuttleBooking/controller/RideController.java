package com.adix.ShuttleBooking.controller;

import com.adix.ShuttleBooking.model.Ride;
import com.adix.ShuttleBooking.repository.IRideRepo;
import com.adix.ShuttleBooking.server.IRideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RideController {
  @Autowired
  private IRideService repo;

  @PostMapping("/createRide")
  public ResponseEntity<String> saveRide(@RequestBody Ride ride){
      String resl=repo.createRide(ride).toString();

      return new ResponseEntity<>("Ride created with id "+resl, HttpStatus.CREATED);
  }

  @PostMapping("/updateRide")
    String updateRide(@RequestBody Ride ride){
      return repo.updateRide(ride);

  }

  @GetMapping("/viewAllRides")
    public List<Ride> getRides(){
      return repo.getAllRides();
  }

  @GetMapping("/getRide")
    public Ride getRideById(@RequestBody Long id){
      return repo.getRide(id);
  }

  @DeleteMapping("/deleteRide")
    public String deleteRide(@RequestBody Long id){
      return repo.deleteRide(id);
  }




}
