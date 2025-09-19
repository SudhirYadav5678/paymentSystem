package com.sudhir.paypalUser.service;

import com.sudhir.paypalUser.model.UserModel;
import com.sudhir.paypalUser.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private  UserRepo userRepo;
    public UserService(UserRepo userRepo){
        this.userRepo=userRepo;
    }


    public UserModel createUser(UserModel user){
        return (UserModel) userRepo.save(user);
    }

    public Optional<UserModel> getUserById(Long id){
        return userRepo.findById(id);
    }

    public List<UserModel> getAllUser(){
        return userRepo.findAll();
    }
}
