package org.example.service;

import static org.junit.jupiter.api.Assertions.*;
import org.example.service.Authentication;
import org.example.Entities.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AuthenticationTest {
   private Authentication auth  ;
   private User testUser;

   @BeforeEach
    void setUp (){
       auth = new Authentication();
       testUser =  new User("sondos@gmail.com", "12323934","customer");
       auth.registerUser(testUser);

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
       boolean result = auth.login("null", "12323934");
        assertFalse(result,"login should fail if email was null");
   }

    @Test
    void login_passnull(){
        boolean result = auth.login("sondos@gmail.com", "null");
        assertFalse(result,"login should fail if password was null");
    }


}