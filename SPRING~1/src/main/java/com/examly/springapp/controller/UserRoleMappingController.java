package com.examly.springapp.controller;

import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.UserRoleMapping;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    private final Map<Integer, UserRoleMapping> store = new LinkedHashMap<>();
    private int seq = 1;

    @PostMapping
    public ResponseEntity<UserRoleMapping> create(@RequestBody UserRoleMapping body) {
        int id = seq++;
        body.setId(id);
        store.put(id, body);
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @GetMapping
    public ResponseEntity<List<UserRoleMapping>> all() {
        return ResponseEntity.ok(new ArrayList<>(store.values()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRoleMapping> get(@PathVariable int id) {
        UserRoleMapping m = store.get(id);
        if (m == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(m);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRoleMapping> update(@PathVariable int id, @RequestBody UserRoleMapping body) {
        UserRoleMapping existing = store.get(id);
        if (existing == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        body.setId(id);
        store.put(id, body);
        return ResponseEntity.ok(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        store.remove(id);
        return ResponseEntity.noContent().build();
    }
    
    // JPQL query endpoints for Day 11-12 tests
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getByUserId(@PathVariable int userId) {
        List<UserRoleMapping> result = store.values().stream()
            .filter(m -> m.getUser() != null && m.getUser().getId() == userId)
            .toList();
        if (result.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getByUserIdAndRoleId(@PathVariable int userId, @PathVariable int roleId) {
        Optional<UserRoleMapping> result = store.values().stream()
            .filter(m -> m.getUser() != null && m.getUser().getId() == userId && 
                        m.getRole() != null && m.getRole().getRoleId() == roleId)
            .findFirst();
        return result.map(ResponseEntity::ok).orElse(ResponseEntity.ok().build());
    }
}
