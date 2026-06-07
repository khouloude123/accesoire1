package com.phone.backend.service;

import com.phone.backend.entity.Accessoire;
import com.phone.backend.repository.AccessoireRepository;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccessoireService {

    private final AccessoireRepository repo;

    public AccessoireService(AccessoireRepository repo) {
        this.repo = repo;
    }

    @CacheEvict(value = "accessoires", allEntries = true)
    public Accessoire save(Accessoire a) {
        return repo.save(a);
    }

    @Cacheable("accessoires")
    public List<Accessoire> getAll() {
        return repo.findAll();
    }

    public Accessoire getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @CacheEvict(value = "accessoires", allEntries = true)
    public void delete(Long id) {
        repo.deleteById(id);
    }
}