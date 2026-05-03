package com.adix.ShuttleBooking.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Ride {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long rideId;
    private LocalDateTime startTime;
    private Integer totalSeats;
    private Integer availabeSeats;
    private RideStatus status;

    @ManyToOne
    @JoinColumn(name = "route_id")
    private Route route;

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public Long getRideId() {
        return rideId;
    }

    public void setRideId(Long rideId) {
        this.rideId = rideId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public Integer getAvailabeSeats() {
        return availabeSeats;
    }

    public void setAvailabeSeats(Integer availabeSeats) {
        this.availabeSeats = availabeSeats;
    }

    public RideStatus getStatus() {
        return status;
    }

    public void setStatus(RideStatus status) {
        this.status = status;
    }

    public Integer getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(Integer totalSeats) {
        this.totalSeats = totalSeats;
    }

    public Ride() {
    }

    public Ride(Long rideId, LocalDateTime startTime, Integer totalSeats, Integer availabeSeats, RideStatus status) {
        this.rideId = rideId;
        this.startTime = startTime;
        this.totalSeats = totalSeats;
        this.availabeSeats = availabeSeats;
        this.status = status;
    }

    @Override
    public String toString() {
        return "Ride{" +
                "rideId=" + rideId +
                ", startTime=" + startTime +
                ", totalSeats=" + totalSeats +
                ", availabeSeats=" + availabeSeats +
                ", status=" + status +
                '}';
    }
}
