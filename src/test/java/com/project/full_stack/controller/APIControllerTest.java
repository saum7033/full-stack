package com.project.full_stack.controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class APIControllerTest {

    @Test
    void testAPIController() {
        APIController apiController = new APIController();
        String result = apiController.apiHomePage();
        assertEquals("API CALLING..", result);
    }
}
