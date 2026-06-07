package com.example.repositories;

import com.example.entities.ThirdEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ThirdEntityRepository extends JpaRepository<ThirdEntity, Long> {
    @Query("select t from ThirdEntity t " +
           "where lower(t.itemName) like lower(concat('%', :searchTerm, '%')) " +
           "or lower(t.manufacturer) like lower(concat('%', :searchTerm, '%'))")
    List<ThirdEntity> search(@Param("searchTerm") String searchTerm);
}
