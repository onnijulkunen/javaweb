package com.example.services;

import com.example.entities.FourthEntity;
import com.example.repositories.FourthEntityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FourthEntityService {

    private final FourthEntityRepository repository;

    public FourthEntityService(FourthEntityRepository repository) {
        this.repository = repository;
    }

    public List<FourthEntity> findAll() {
        return repository.findAll();
    }

    public FourthEntity save(FourthEntity entity) {
        return repository.save(entity);
    }

    public void delete(FourthEntity entity) {
        repository.delete(entity);
    }
}
