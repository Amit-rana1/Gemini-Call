package com.example.geminiapi.Controller;

import com.example.geminiapi.Model.UserModel;
import com.example.geminiapi.Service.UserService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@CrossOrigin(origins = "*")
@RestController
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    //create - Post
    @PostMapping("/add-user")
    public UserModel addRequest(@RequestBody UserModel user){
        return service.addRequest(user);
    }


}
