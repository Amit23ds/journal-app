package com.amit.journalApp.service;

import com.amit.journalApp.entity.User;
import com.amit.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@Disabled
@SpringBootTest
public class UserServiceTests {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

    @Disabled
    @Test
    public void testFindByUsername() {
        assertEquals(4,2+2);
        assertNotNull(userRepository.findByUsername("vaibhav"));
    }

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,10,12",

    })
    public void test(int a,int b,int expected) {
        assertEquals(expected,a+b);
    }

    @ParameterizedTest
    @ArgumentsSource(UserArgumentsProvider.class)
    public void testSaveNewUserName(User user) {
        assertTrue(userService.saveNewUser(user));
    }

}
