package com.practiseapp.userservice.controller;

import com.practiseapp.userservice.service.UserServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
//@RequestMapping("users")
public class UserController {

    // UserServiceImpl userService;

    @GetMapping("/test")
    public ResponseEntity<?> getUserByEmail(){
        try {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/data")
    public ResponseEntity<String> getData() {
        String data = "Hello, World!";
        return ResponseEntity.ok(data); // Returns 200 OK
    }



    //public
}
