package com.project.full_stack.service;

import org.springframework.stereotype.Service;

@Service

public class HomePageService {

    public String getHomePageContent(){
        return "This is Home Page";
    }
}
