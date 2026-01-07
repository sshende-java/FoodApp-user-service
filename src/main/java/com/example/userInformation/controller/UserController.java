package com.example.userInformation.controller;

import com.example.userInformation.dto.UserDTO;
import com.example.userInformation.entity.User;
import com.example.userInformation.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/addUser")
    public ResponseEntity<UserDTO> addUser(@RequestBody UserDTO userDTO){
         UserDTO savedUser = userService.addUser(userDTO);
         return  new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @GetMapping("/fetchUserById/{userId}")
    public ResponseEntity<UserDTO> fetchUserById(@PathVariable Integer userId){
      UserDTO dto =  userService.fetchUserById(userId);
      if(dto!=null) {
          return new ResponseEntity<>(dto, HttpStatus.OK);
      }else  {
          return new ResponseEntity<>(HttpStatus.NOT_FOUND);
      }
    }

}
