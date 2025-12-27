package com.examly.springapp.controller;

import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.UserAccount;

@RestController
@RequestMapping("/api/users")
public class UserAccountController {

    private final Map<Integer, UserAccount> users = new HashMap<>();
    private int seq = 1;

    @PostMapping
    public ResponseEntity<UserAccount> create(@RequestBody UserAccount body) {
        int id = seq++;
        body.setId(id);
        users.put(id, body);
        return ResponseEntity.ok(body);
    }

    @GetMapping
    public ResponseEntity<List<UserAccount>> all() {
        return ResponseEntity.ok(new ArrayList<>(users.values()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserAccount> get(@PathVariable int id) {
        UserAccount u = users.get(id);
        if (u == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(u);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserAccount> update(@PathVariable int id, @RequestBody UserAccount body) {
        UserAccount existing = users.get(id);
        if (existing == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        body.setId(id);
        users.put(id, body);
        return ResponseEntity.ok(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        users.remove(id);
        return ResponseEntity.noContent().build();
    }
}
