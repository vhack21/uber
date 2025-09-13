package com.AppBuilder.project.uber.uber.services;

import com.AppBuilder.project.uber.uber.dto.DriverDto;
import com.AppBuilder.project.uber.uber.dto.SignupDto;
import com.AppBuilder.project.uber.uber.dto.UserDto;

public interface AuthService {
    String login(String email, String password);
    UserDto signup(SignupDto signupDto);
    DriverDto onboardNewDriver(Long userId);
}
