package com.example.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.Set;

@Entity
public class FourthEntity {

    @Id
    @GeneratedValue
    private Long id;

    @NotBlank
    private String status;

    @ManyToMany(mappedBy = "fourthEntities")
    private Set<MyEntity> myEntities;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Set<MyEntity> getMyEntities() {
        return myEntities;
    }

    public void setMyEntities(Set<MyEntity> myEntities) {
        this.myEntities = myEntities;
    }
}
