package com.project.full_stack.controller;


import com.project.full_stack.service.APIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class APIController {
    @Autowired
    APIService apiService = new APIService();

    @GetMapping
    public String apiHomePage(){
        return apiService.apiServicing();
    }
}



