package com.example.repositories;

import com.example.entities.SecondEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface SecondEntityRepository extends JpaRepository<SecondEntity, Long> {
    @Query("select s from SecondEntity s " +
           "where lower(s.description) like lower(concat('%', :searchTerm, '%')) " +
           "or lower(s.note) like lower(concat('%', :searchTerm, '%'))")
    List<SecondEntity> search(@Param("searchTerm") String searchTerm);
}
