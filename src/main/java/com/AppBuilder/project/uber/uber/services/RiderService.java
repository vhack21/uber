package com.AppBuilder.project.uber.uber.services;

import com.AppBuilder.project.uber.uber.dto.DriverDto;
import com.AppBuilder.project.uber.uber.dto.RideDto;
import com.AppBuilder.project.uber.uber.dto.RideRequestDto;
import com.AppBuilder.project.uber.uber.dto.RiderDto;

import java.util.List;

public interface RiderService {
    RideRequestDto requestRide(RideRequestDto rideRequestDto);
    RideDto cancelRide(Long rideId);
    DriverDto rateDriver(Long rideId, Integer rating);
    RiderDto getMyProfile();
    List<RideDto> getAllMyRides();
}
