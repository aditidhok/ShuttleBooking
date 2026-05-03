package com.adix.ShuttleBooking.server;

import com.adix.ShuttleBooking.exception.DuplicateBookingException;
import com.adix.ShuttleBooking.exception.RideNotFoundException;
import com.adix.ShuttleBooking.exception.SeatsNotAvailableException;
import com.adix.ShuttleBooking.exception.UserNotFoundException;
import com.adix.ShuttleBooking.model.*;
import com.adix.ShuttleBooking.repository.IBookingRepo;
import com.adix.ShuttleBooking.repository.IRideRepo;
import com.adix.ShuttleBooking.repository.IUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingImpl implements IBookingService{
    @Autowired
    private IBookingRepo repo;

    @Autowired
    private IRideRepo rideRepo;

    @Autowired
    private IUserRepo userRepo;

    @Override
    public Long bookRide(Booking book) {
        Ride ride=rideRepo.findById(book.getRide().getRideId()).orElseThrow(()-> new RideNotFoundException("Ride not found"));
        User user=userRepo.findById(book.getUser().getId()).orElseThrow(()->new UserNotFoundException("User not found"));
        book.setRide(ride);
        book.setUser(user);
        if(repo.existsByUserAndRide(user,ride)){
            throw new DuplicateBookingException("User already booked this ride");
        }
        if(ride.getAvailabeSeats()>0 && ride.getStatus()==RideStatus.SCHEDULED){
            ride.setAvailabeSeats(ride.getAvailabeSeats()-1);
            book.setBookedAt(LocalDateTime.now());
            book.setStatus(BookingStatus.CONFIRMED);
            rideRepo.save(ride);
            return repo.save(book).getId();
        }else
            throw new SeatsNotAvailableException("No seats available for this ride");

    }

    @Override
    public List<Booking> fetchAllBookings() {
        return repo.findAll();
    }

    @Override
    public String cancelBooking(Long id) {
        Booking b=repo.findById(id).orElseThrow(()->new RuntimeException("Booking not found"));
        Ride r=b.getRide();
        r.setAvailabeSeats(r.getAvailabeSeats()+1);
        rideRepo.save(r);
        b.setStatus(BookingStatus.CANCELLED);
        //repo.deleteById(id);
        return "Booking cancelled successfully";
    }

    @Override
    public Booking getBookingById(Long id) {
        return repo.findById(id).orElseThrow(()->new RuntimeException("Booking not found with id "+id));
    }
}
