package com.example.Ecommerce.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/user/profile")
    public String userProfile(){
        return "User profile accessed";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(){
        return "Admin dashboard accessed";
    }
}