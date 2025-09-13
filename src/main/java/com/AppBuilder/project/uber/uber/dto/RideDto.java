package com.AppBuilder.project.uber.uber.dto;

import com.AppBuilder.project.uber.uber.entities.Driver;
import com.AppBuilder.project.uber.uber.entities.Rider;
import com.AppBuilder.project.uber.uber.entities.enums.PaymentMethod;
import com.AppBuilder.project.uber.uber.entities.enums.RideStatus;
import org.locationtech.jts.geom.Point;

import java.time.LocalDateTime;

public class RideDto {
    private Long id;

    private Point pickupLocation;

    private Point dropoffLocation;

    private LocalDateTime createdTime;

    private Rider rider;

    private Driver driver;

    private PaymentMethod paymentMethod;

    private RideStatus rideStatus;

    private Double fare;

    private LocalDateTime startedAt;

    private LocalDateTime endedAt;
}
