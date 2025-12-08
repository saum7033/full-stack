package com.project.full_stack.controller;

import com.project.full_stack.service.HomePageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomePageController {

    HomePageService homePageService;

    HomePageController () {
        this.homePageService = new HomePageService();
    }

    @GetMapping
    public String homePage(){
        return homePageService.getHomePageContent();
    }

}

