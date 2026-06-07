package com.phone.backend.controller;

import com.phone.backend.entity.Accessoire;
import com.phone.backend.service.AccessoireService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/accessoires")
@CrossOrigin("*")
public class AccessoireController {

    private final AccessoireService service;

    public AccessoireController(AccessoireService service) {
        this.service = service;
    }

    @PostMapping
    public Accessoire add(@RequestBody Accessoire a) {
        return service.save(a);
    }

    @GetMapping
    public List<Accessoire> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Accessoire one(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Accessoire update(@PathVariable Long id, @RequestBody Accessoire a) {
        a.setId(id);
        return service.save(a);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}