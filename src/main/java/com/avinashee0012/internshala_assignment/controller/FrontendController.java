package com.avinashee0012.internshala_assignment.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class FrontendController {

    @GetMapping("/")
    public String index(){
        return "index.html";
    }
    
    @GetMapping("/register")
    public String register(){
        return "register.html";
    }

    @GetMapping("/login")
    public String login(){
        return "login.html";
    }

    @GetMapping("/add-car")
    public String addCar(){
        return "add-car.html";
    }

    @GetMapping("/list-cars")
    public String listCars(){
        return "list-cars.html";
    }

    @GetMapping("/rent-car")
    public String rentCar(){
        return "rent-car.html";
    }

    @GetMapping("/booked-cars")
    public String bookedCars(){
        return "booked-cars.html";
    }

}
