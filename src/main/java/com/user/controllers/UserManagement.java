package com.user.controllers;

import com.user.dto.ResponseDto;
import com.user.dto.User;
import com.user.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserManagement {

    @Autowired
    private UserService userService;

    @GetMapping("/getUser")
    public ResponseDto<User> getUser(@RequestParam String phone) {
        ResponseDto<User> responseDto = new ResponseDto<>();
        try {
            responseDto.setResponse(userService.getUser(phone));
        }catch (Exception e){
            responseDto.setErrorMessage(e.getMessage());
            responseDto.setResponseCode("FAILURE");
        }

        return responseDto;
    }

    @GetMapping("/getAllUsers")
    public ResponseDto getAllUsers(){
        ResponseDto<List<User>> responseDto = new ResponseDto<>();
        responseDto.setResponse(userService.getAllUsers());
        return responseDto;
    }

    @PostMapping("/addUser")
    public ResponseDto addUser(@RequestBody User user){
        ResponseDto responseDto = new ResponseDto();
        String responseMessage = "User Successfully Added!";

        try{
            userService.addUser(user);
            responseDto.setErrorMessage(responseMessage);
        }catch (Exception e){
            responseDto.setErrorMessage(e.getMessage());
            responseDto.setResponseCode("FAILURE");
        }

        return responseDto;
    }



}