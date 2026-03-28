package com.hibernate.crud.service;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.OwnerPetPrimaryKey;
import com.hibernate.crud.exception.DuplicateOwnerException;
import com.hibernate.crud.exception.OwnerNotFoundException;

import java.util.List;

public interface OwnerService {

    void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerException;

    OwnerDTO findOwner(OwnerPetPrimaryKey ownerPetId) throws OwnerNotFoundException;

    void updatePetDetails(OwnerPetPrimaryKey ownerPetId, String petName) throws OwnerNotFoundException;

    void deleteOwner(OwnerPetPrimaryKey ownerPetId) throws OwnerNotFoundException;

    List<OwnerDTO> findAllOwners();
}