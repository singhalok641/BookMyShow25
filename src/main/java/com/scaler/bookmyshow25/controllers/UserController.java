package com.scaler.bookmyshow25.controllers;

import com.scaler.bookmyshow25.dtos.ResponseStatus;
import com.scaler.bookmyshow25.dtos.SignUpRequestDto;
import com.scaler.bookmyshow25.dtos.SignUpResponseDto;
import com.scaler.bookmyshow25.models.User;
import com.scaler.bookmyshow25.services.UserService;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public SignUpResponseDto signUp(SignUpRequestDto requestDto) {
        // TODO: Handle the exceptions
        User user = userService.signUp(requestDto.getName(), requestDto.getPassword(), requestDto.getEmail());

        SignUpResponseDto responseDto = new SignUpResponseDto();
        responseDto.setUserId(user.getId());
        responseDto.setResponseStatus(ResponseStatus.SUCCESS);

        return responseDto;
    }

    // Implement Login functionality
}
