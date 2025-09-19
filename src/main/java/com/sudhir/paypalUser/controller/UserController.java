package com.sudhir.paypalUser.controller;

import com.sudhir.paypalUser.model.UserModel;
import com.sudhir.paypalUser.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;
    public UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/create")
    public ResponseEntity<UserModel> createUser(@RequestBody UserModel user){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(user));

    }

    @GetMapping("/{id}")
    public ResponseEntity<UserModel> getUserById(@PathVariable Long id){
        return userService.getUserById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/all-user")
    public ResponseEntity<List<UserModel>> getAllUser(){
        return ResponseEntity.ok(userService.getAllUser());
    }
}
