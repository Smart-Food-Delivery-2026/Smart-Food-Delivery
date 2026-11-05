package org.example.service;

import static org.junit.jupiter.api.Assertions.*;
import org.example.service.Authentication;
import org.example.Entities.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AuthenticationTest {
   private Authentication auth  ;
   private User testUser;
   private User testmanager;

   @BeforeEach
    void setUp (){
       auth = new Authentication();
       testUser =  new User("sondos@gmail.com", "12323934","customer");
       testmanager = new User("layan@gmail.com", "12323", "manager");
       auth.registerUser(testUser);
       auth.registerUser(testmanager);

   }

   @Test
    void loginSuccess(){
       boolean result = auth.login("sondos@gmail.com", "12323934");
       assertTrue(result, "login should succeed");
   }

   @Test
    void loginfail_password(){
       boolean result = auth.login("sondos@gmail.com", "12323");
       assertFalse(result,"Login should fail with incorrect password");
   }

   @Test
    void loginfail_email(){
       boolean result = auth.login("sonS@gmail.com", "12323934");
        assertFalse(result , "Login should fail with incorrect email");
   }

   @Test
    void login_null(){
       boolean result = auth.login(null, "12323934");
        assertFalse(result,"login should fail if email was null");
   }

    @Test
    void login_passnull(){
        boolean result = auth.login("sondos@gmail.com", null);
        assertFalse(result,"login should fail if password was null");
    }

    @Test
    void ValidManager() {
        LoginResult result = auth.authenticate("layan@gmail.com", "12323");
        assertTrue(result.isSuccess());
        assertEquals("manager", result.getRole());
    }

    @Test
    void WrongPassword() {
        LoginResult result = auth.authenticate("sondos@gmail.com", "123");
        assertFalse(result.isSuccess());
        assertEquals("Invalid email or password.", result.getMessage());
        assertNull(result.getRole());
    }

    @Test
    void UnknownEmail() {
        LoginResult result = auth.authenticate("lll@gmail.com", "12323");
        assertFalse(result.isSuccess());
        assertEquals("Invalid email or password.", result.getMessage());
    }

    @Test
    void MissingInput() {
        assertEquals("Email and password are required.", auth.authenticate(null, "12323").getMessage());
        assertEquals("Email and password are required.", auth.authenticate("layan@gmail.com", null).getMessage());
        assertEquals("Email and password are required.", auth.authenticate("  ", "12323").getMessage());
    }

}