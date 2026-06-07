package com.example.services;

import com.example.entities.SecondEntity;
import com.example.repositories.SecondEntityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SecondEntityService {

    private final SecondEntityRepository repository;

    public SecondEntityService(SecondEntityRepository repository) {
        this.repository = repository;
    }

    public List<SecondEntity> findAll(String stringFilter) {
        if (stringFilter == null || stringFilter.isEmpty()) {
            return repository.findAll();
        } else {
            return repository.search(stringFilter);
        }
    }

    public SecondEntity save(SecondEntity entity) {
        return repository.save(entity);
    }

    public void delete(SecondEntity entity) {
        repository.delete(entity);
    }
}
