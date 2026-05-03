package com.adix.ShuttleBooking.controller;

import com.adix.ShuttleBooking.model.Booking;
import com.adix.ShuttleBooking.model.Ride;
import com.adix.ShuttleBooking.model.User;
import com.adix.ShuttleBooking.repository.IBookingRepo;
import com.adix.ShuttleBooking.repository.IRideRepo;
import com.adix.ShuttleBooking.repository.IUserRepo;
import com.adix.ShuttleBooking.server.BookingImpl;
import com.adix.ShuttleBooking.server.IBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookingController {
    @Autowired
    private IBookingService bookingRepo;



    @PostMapping("/createBooking")
    public Long newBooking(@RequestBody Booking b){

        return bookingRepo.bookRide(b);
    }

    @GetMapping("/allBookings")
    public List<Booking> getAll(){
        return bookingRepo.fetchAllBookings();
    }

    @DeleteMapping("/cancelBooking")
    public String delete(@RequestBody Long id){
        return bookingRepo.cancelBooking(id);
    }

    @GetMapping("/getBookingById")
    public Booking getById(@RequestBody Long id){
        return bookingRepo.getBookingById(id);
    }
}
