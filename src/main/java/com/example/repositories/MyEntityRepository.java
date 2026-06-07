package com.example.repositories;

import com.example.entities.MyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MyEntityRepository extends JpaRepository<MyEntity, Long> {

    @Query("select e from MyEntity e " +
        "where lower(e.name) like lower(concat('%', :searchTerm, '%')) " +
        "or lower(e.email) like lower(concat('%', :searchTerm, '%'))")
    List<MyEntity> search(@Param("searchTerm") String searchTerm);
}
