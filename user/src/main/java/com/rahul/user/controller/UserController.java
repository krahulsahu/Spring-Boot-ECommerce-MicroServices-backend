package com.rahul.user.controller;

import com.rahul.user.model.User;
import com.rahul.user.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        User user = service.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();  // 404 instead of 500
        }
        return ResponseEntity.ok(user);
    }


    @PostMapping
    public User createUser(@RequestBody User user) {
        return service.saveUser(user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return "User deleted with id: " + id;
    }
}
