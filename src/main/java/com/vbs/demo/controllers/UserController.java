package com.vbs.demo.controllers;

import com.vbs.demo.dto.DisplayDto;
import com.vbs.demo.dto.LoginDto;
import com.vbs.demo.models.User;
import com.vbs.demo.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")//for communication between different ports of the frontend and backend
public class UserController {
    @Autowired
    UserRepo userRepo;
    @PostMapping("/register")//api key
    public String register(@RequestBody User user)
    {
        userRepo.save(user);//saves the information to the user table in database
        return "Successfully Registered";
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginDto u)
    {
        User user = userRepo.findByUsername(u.getUsername());//here the User class can be used cause first the User class is refered to make the database table but now its free so we can use this User class and get the values from user table and store in it
        if(user == null)
        {
            return "User Not Found";
        }
        if(!user.getPassword().equals(u.getPassword()))//here user.getPassword().equals(u.getPassword()) because it checks the userpassword with the login user entered password if it equals then condition passes but if it is not equal so here we use the ! which is negation so if it is not equal then if block runs
        {
            return "Password Incorrect";
        }
        if(!user.getRole().equals(u.getRole()))//same as the password
        {
            return "Role Not Found";
        }
        return String.valueOf(user.getId());//String.valueOf(user.getId()) it is used to convert the user id into string because we dont want to use that integer for arithmetic operations
    }
    @GetMapping("/get-details/{id}")//here /get-details/{id} is the api key and the get-details is given from the frontend
    public DisplayDto display(@PathVariable int id)//here we use the get method so we use the @pathvariable and this is the single information so we create a new variable id
    {
        User user = userRepo.findById(id)
                .orElseThrow(()->new RuntimeException("User Not Found"));//here we get the user information by id all the 7 informations
        DisplayDto displayDto = new DisplayDto();
        displayDto.setUsername(user.getUsername());//sets the username in displaydto from user table
        displayDto.setBalance(user.getBalance());//same
        return displayDto;
    }

}
