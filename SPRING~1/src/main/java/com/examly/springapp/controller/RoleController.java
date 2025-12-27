package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Role;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final Map<Integer, Role> store = new HashMap<>();
    private int seq = 1;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody(required = false) Role body) {
        if (body == null || body.getRoleName() == null || body.getRoleName().isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        int id = seq++;
        Role saved = new Role(id, body.getRoleName());
        store.put(id, saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<Role>> getAll() {
        return ResponseEntity.ok(new ArrayList<>(store.values()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Role> getById(@PathVariable int id) {
        Role r = store.get(id);
        if (r == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(r);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Role> update(@PathVariable int id, @RequestBody Role body) {
        Role existing = store.get(id);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        existing.setRoleName(body.getRoleName());
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        store.remove(id);
        return ResponseEntity.noContent().build();
    }

    // Pagination endpoint for tests: /api/roles/page/{page}/{size}
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Role>> getPage(
            @PathVariable int page,
            @PathVariable int size) {
        Pageable pageable = PageRequest.of(page, size); // Sort: UNSORTED -> provides sort fields in JSON
        List<Role> all = new ArrayList<>(store.values());
        int total = all.size();
        int from = Math.min(page * size, total);
        int to = Math.min(from + size, total);
        List<Role> content = all.subList(from, to).stream().collect(Collectors.toList());
        Page<Role> result = new PageImpl<>(content, pageable, total);
        return ResponseEntity.ok(result);
    }
}
