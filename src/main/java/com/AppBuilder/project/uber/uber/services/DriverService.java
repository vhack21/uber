package com.AppBuilder.project.uber.uber.services;

import com.AppBuilder.project.uber.uber.dto.DriverDto;
import com.AppBuilder.project.uber.uber.dto.RideDto;
import com.AppBuilder.project.uber.uber.dto.RiderDto;

import java.util.List;

public interface DriverService {
    RideDto acceptRide(Long rideId);
    RideDto cancelRide(Long rideId);
    RideDto startRide(Long rideId);
    RideDto endRide(Long rideId);
    RiderDto rateRider(Long rideId, Integer rating);
    DriverDto getMyProfile();
    List<RideDto> getAllMyRides();
}
