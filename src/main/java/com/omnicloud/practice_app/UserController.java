package com.omnicloud.practice_app;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController               // Handles HTTP requests + auto-converts return values to JSON
@RequestMapping("/users")     // All endpoints here start with /users
public class UserController {

    // In-memory store — no database yet, just a Map
    private final Map<Integer, String> users = new HashMap<>();
    private int nextId = 1;

    // GET /users — returns all users as JSON
    @GetMapping
    public Map<Integer, String> getAllUsers() {
        return users;  // Spring+Jackson converts this to {"1":"Arjun","2":"Priya"}
    }

    // GET /users/1 — returns one user
    @GetMapping("/{id}")
    public String getUser(@PathVariable int id) {
        // @PathVariable pulls {id} out of the URL
        if (!users.containsKey(id)) {
            return "User not found";
        }
        return users.get(id);
    }

    // POST /users — creates a new user
    @PostMapping
    public String createUser(@RequestBody Map<String, String> body) {
        // @RequestBody reads JSON from request body → {"name":"Arjun"} → body.get("name")
        String name = body.get("name");
        if (name == null || name.isBlank()) {
            return "Name cannot be empty";
        }
        users.put(nextId, name);
        String response = "User created with id: " + nextId;
        nextId++;
        return response;
    }

    @PutMapping("/{id}")
    public String updateUser(@PathVariable int id, @RequestBody Map<String, String> body) {
        if (!users.containsKey(id)) {
            return "User not found";
        }
        String newName = body.get("name");
        if (newName == null || newName.isBlank()) {
            return "Name cannot be empty";
        }
        users.put(id, newName);        // put() replaces the existing value for that key
        return "Updated: " + newName;
    }

    // DELETE /users/1 — removes a user
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        if (!users.containsKey(id)) {
            return "User not found";
        }
        return "Deleted: " + users.remove(id);
    }
}
