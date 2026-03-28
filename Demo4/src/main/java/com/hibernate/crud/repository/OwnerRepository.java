package com.hibernate.crud.repository;

import com.hibernate.crud.entity.Owner;
import com.hibernate.crud.entity.OwnerPetPrimaryKey;

import java.util.List;

public interface OwnerRepository {

    void saveOwner(Owner owner);

    Owner findOwner(OwnerPetPrimaryKey ownerPetId);

    void updatePetDetails(OwnerPetPrimaryKey ownerPetId, String petName);

    void deleteOwner(OwnerPetPrimaryKey ownerPetId);

    List<Owner> findAllOwners();
}