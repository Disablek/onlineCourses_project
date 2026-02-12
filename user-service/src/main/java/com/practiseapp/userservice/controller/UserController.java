package com.practiseapp.userservice.controller;

import com.practiseapp.userservice.dto.UserDto;
import com.practiseapp.userservice.service.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("users")
@RequiredArgsConstructor
public class UserController {

     final UserServiceImpl userService;

    @PostMapping("/create")
    public ResponseEntity<?> CreateUser(@RequestBody UserDto userDto) {
        UserDto createdUser = userService.CreateUser(userDto);
        if (createdUser != null) {
            return ResponseEntity.ok(createdUser);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(null);
        }
    }

    @GetMapping("/get/{email}")
    public ResponseEntity<UserDto> getUser(@PathVariable String email) {
        UserDto userDto = userService.getUserByEmail(email);

        if (userDto != null) {
            return ResponseEntity.ok(userDto);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(null);
        }
    }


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
