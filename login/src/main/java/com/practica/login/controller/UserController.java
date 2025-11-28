package com.practica.login.controller;

import com.practica.login.model.User;
import com.practica.login.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userServ;

    @PostMapping("/create")
    public ResponseEntity<String> saveUser(@RequestBody User user){
        this.userServ.getUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("Creado correctamente");
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<User>> findAll(){
        List<User> users =  this.userServ.findAll();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id){
        User user =  this.userServ.findById(id);
        return ResponseEntity.ok(user);
    }
}
