
package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin
public class AuthController {

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody Map<String,String> data){
        String token = "dummy-jwt-token"; // replace with real JWT logic
        return Map.of("token", token);
    }
}
