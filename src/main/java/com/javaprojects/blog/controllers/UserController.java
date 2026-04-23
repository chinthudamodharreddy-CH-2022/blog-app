package com.javaprojects.blog.controllers;

import com.javaprojects.blog.payloads.ApiResponse;
import com.javaprojects.blog.payloads.UserDto;
import com.javaprojects.blog.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    //create user
    @PostMapping("/")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody  UserDto userDto) {
        UserDto createduserDto = this.userService.createUser(userDto);
        return new ResponseEntity<>(createduserDto, HttpStatus.CREATED);

    }


    //get user by id
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable int userId){
        UserDto user=this.userService.getUserById(userId);
        return  ResponseEntity.ok(user);
    }

    //get all users
    @GetMapping("/allUsers")
    public ResponseEntity<List<UserDto>> getAllUsers(){
        return ResponseEntity.ok(this.userService.getAllUsers());
    }

    //update user
    @PutMapping("/update/{userId}")
    public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto, @PathVariable Integer userId){
       UserDto updatedUser= this.userService.updateUser(userDto,userId);
       return  ResponseEntity.ok(updatedUser);
    }

    //delete user
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Integer userId){
        this.userService.deleteUser(userId);
        return new ResponseEntity<ApiResponse>(new ApiResponse("user deleted successfully",true),HttpStatus.OK);

    }


}
