package com.RestApi.RestApi.Controller;
import com.RestApi.RestApi.Service.UserService;
import com.RestApi.RestApi.dto.Userdto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService _service;

    public UserController(UserService service) {
        this._service = service;
    }

    @GetMapping
    public List<Userdto> getAllUser(){

       return this._service.getAllUser();
    }
}
