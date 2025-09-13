package com.AppBuilder.project.uber.uber.services;

import com.AppBuilder.project.uber.uber.dto.RideRequestDto;
import com.AppBuilder.project.uber.uber.entities.Driver;
import com.AppBuilder.project.uber.uber.entities.Ride;
import com.AppBuilder.project.uber.uber.entities.enums.RideStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

public interface RideService {

    Ride getRideById(Long rideId);
    void matchWithDrivers(RideRequestDto rideRequestDto);
    Ride createNewRide(RideRequestDto rideRequestDto, Driver driver);
    Ride updateRideStatus(Long rideId, RideStatus rideStatus);
    Page<Ride> getAllRidesofRider(Long riderId, PageRequest pageRequest);
    Page<Ride> getAllRidesofDriver(Long driverId, PageRequest pageRequest);
}
