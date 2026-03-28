package com.hibernate.crud.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

import java.io.Serializable;
import java.util.Objects;

public class OwnerPetPrimaryKey implements Serializable {
    private int id;
    private int petId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPetId() {
        return petId;
    }

    public void setPetId(int petId) {
        this.petId = petId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OwnerPetPrimaryKey that = (OwnerPetPrimaryKey) o;
        return id == that.id && petId == that.petId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, petId);
    }
}
