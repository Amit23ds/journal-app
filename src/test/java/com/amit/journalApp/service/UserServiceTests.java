package com.amit.journalApp.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class UserServiceTests {
    @Autowired
    private UserService userService;

    @Test
    public void testFindByUsername() {
        Assertions.assertAll(4,
                () -> Assertions.assertThrows(IllegalArgumentException.class, () -> {
                    userService.findByUsername("journey");
                });
    }
}
