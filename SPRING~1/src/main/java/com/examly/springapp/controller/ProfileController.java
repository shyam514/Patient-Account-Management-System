package com.examly.springapp.controller;

import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Profile;
import com.examly.springapp.model.UserAccount;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    private final Map<Long, Profile> profiles = new HashMap<>();
    private long seq = 1L;

    @PostMapping
    public ResponseEntity<Profile> create(@RequestBody Profile body) {
        long id = seq++;
        body.setProfileId(id);
        profiles.put(id, body);
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @GetMapping
    public ResponseEntity<List<Profile>> all() {
        return ResponseEntity.ok(new ArrayList<>(profiles.values()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profile> get(@PathVariable Long id) {
        Profile p = profiles.get(id);
        if (p == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(p);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profile> update(@PathVariable Long id, @RequestBody Profile body) {
        Profile existing = profiles.get(id);
        if (existing == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        body.setProfileId(id);
        profiles.put(id, body);
        return ResponseEntity.ok(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        profiles.remove(id);
        return ResponseEntity.noContent().build();
    }
    
    // JPQL query endpoints for Day 12 tests
    @GetMapping("/name/{firstName}")
    public ResponseEntity<List<Profile>> getByName(@PathVariable String firstName) {
        List<Profile> result = profiles.values().stream()
            .filter(p -> firstName.equals(p.getFirstName()))
            .toList();
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/search/{firstName}/{address}")
    public ResponseEntity<List<Profile>> getByNameAndAddress(@PathVariable String firstName, @PathVariable String address) {
        List<Profile> result = profiles.values().stream()
            .filter(p -> firstName.equals(p.getFirstName()) && address.equals(p.getAddress()))
            .toList();
        return ResponseEntity.ok(result);
    }
}
