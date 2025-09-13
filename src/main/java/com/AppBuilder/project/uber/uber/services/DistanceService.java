package com.AppBuilder.project.uber.uber.services;

import org.geolatte.geom.Point;

public interface DistanceService {
    double calculateDistance(Point src, Point dest);
}
