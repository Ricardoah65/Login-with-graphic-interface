package com.practica.login.service;

import com.practica.login.model.User;
import com.practica.login.repository.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private IUserRepository userRepo;

    public void getUser(User user){
        this.userRepo.save(user);
    }

    public List<User> findAll(){
        return this.userRepo.findAll();
    }

    public User findById(Long id){
        return userRepo.findById(id)
                .orElseThrow(()-> new RuntimeException("no se encontro el user"));
    }
}
