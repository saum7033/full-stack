package com.project.full_stack.controller;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HomePageControllerTest {

    @Test
    void testHomePage() {
        HomePageController homePageController = new HomePageController();
        String result = homePageController.homePage();
        assertEquals("This is Home Page", result);
    }
}
