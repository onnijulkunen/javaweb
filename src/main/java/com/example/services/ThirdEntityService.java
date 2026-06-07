package com.example.services;

import com.example.entities.ThirdEntity;
import com.example.repositories.ThirdEntityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ThirdEntityService {

    private final ThirdEntityRepository repository;

    public ThirdEntityService(ThirdEntityRepository repository) {
        this.repository = repository;
    }

    public List<ThirdEntity> findAll(String stringFilter) {
        if (stringFilter == null || stringFilter.isEmpty()) {
            return repository.findAll();
        } else {
            return repository.search(stringFilter);
        }
    }

    public ThirdEntity save(ThirdEntity entity) {
        return repository.save(entity);
    }

    public void delete(ThirdEntity entity) {
        repository.delete(entity);
    }
}
