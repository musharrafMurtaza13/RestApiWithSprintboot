package com.RestApi.RestApi.Controller;
import com.RestApi.RestApi.Service.UserService;
import com.RestApi.RestApi.dto.Userdto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    // Spring 4.3+ me single constructor par @Autowired optional hota hai
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 1. GET ALL USERS
    @GetMapping
    public ResponseEntity<List<Userdto>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUser());
    }

    // 2. GET USER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Userdto> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // 3. CREATE USER
    @PostMapping
    public ResponseEntity<Userdto> createUser(@RequestBody Userdto userDto) {
        Userdto createdUser = userService.createUser(userDto);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    // 4. UPDATE USER
    @PutMapping("/{id}")
    public ResponseEntity<Userdto> updateUser(@PathVariable Long id, @RequestBody Userdto userDto) {
        Userdto updatedUser = userService.updateUser(id, userDto);
        return ResponseEntity.ok(updatedUser);
    }

    // 5. DELETE USER
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
