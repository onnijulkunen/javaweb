package com.example.services;

import com.example.entities.MyEntity;
import com.example.repositories.MyEntityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyEntityService {

    private final MyEntityRepository repository;

    public MyEntityService(MyEntityRepository repository) {
        this.repository = repository;
    }

    public List<MyEntity> findAll(String stringFilter) {
        if (stringFilter == null || stringFilter.isEmpty()) {
            return repository.findAll();
        } else {
            return repository.search(stringFilter);
        }
    }

    public long count() {
        return repository.count();
    }

    public MyEntity save(MyEntity entity) {
        return repository.save(entity);
    }

    public void delete(MyEntity entity) {
        repository.delete(entity);
    }
}
