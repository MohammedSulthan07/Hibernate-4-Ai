package com.hibernate.crud.service.impl;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.hibernate.crud.config.PropertiesConfig;
import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.OwnerPetPrimaryKey;
import com.hibernate.crud.exception.DuplicateOwnerException;
import com.hibernate.crud.exception.OwnerNotFoundException;
import com.hibernate.crud.repository.OwnerRepository;
import com.hibernate.crud.service.OwnerService;
import com.hibernate.crud.util.MapperUtil;
import com.hibernate.crud.repository.impl.OwnerRepositoryImpl;
import com.hibernate.crud.entity.Owner;
import org.springframework.stereotype.Service;

@Service
public class OwnerServiceImpl implements OwnerService {
    private OwnerRepository ownerRepository;
    private static final String OWNER_ALREADY_EXISTS = "owner.already.exists";
    private static final String OWNER_NOT_FOUND = "owner.not.found";
    private static final PropertiesConfig PROPERTIES_CONFIG = PropertiesConfig.getInstance();

    public OwnerServiceImpl(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    @Override
    public void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerException {
        OwnerPetPrimaryKey ownerPetPrimaryKey=new OwnerPetPrimaryKey();
        ownerPetPrimaryKey.setId(ownerDTO.getId());
        ownerPetPrimaryKey.setPetId(ownerDTO.getPetId());
        Owner existingOwner = ownerRepository.findOwner(ownerPetPrimaryKey);
        if (Objects.nonNull(existingOwner)) {
            throw new DuplicateOwnerException(
                    String.format(PROPERTIES_CONFIG.getProperty(OWNER_ALREADY_EXISTS), ownerDTO.getId()));
        }
        Owner owner = MapperUtil.convertOwnerDtoToEntity(ownerDTO);
        ownerRepository.saveOwner(owner);
    }

    @Override
    public OwnerDTO findOwner(OwnerPetPrimaryKey ownerPetId) throws OwnerNotFoundException {
        Owner owner = ownerRepository.findOwner(ownerPetId);
        if (Objects.isNull(owner)) {
            throw new OwnerNotFoundException(String.format(PROPERTIES_CONFIG.getProperty(OWNER_NOT_FOUND), ownerPetId));
        }
        return MapperUtil.convertOwnerEntityToDto(owner);
    }

    @Override
    public void updatePetDetails(OwnerPetPrimaryKey ownerPetId, String petName) throws OwnerNotFoundException {
        Owner owner = ownerRepository.findOwner(ownerPetId);
        if (Objects.isNull(owner)) {
            throw new OwnerNotFoundException(String.format(PROPERTIES_CONFIG.getProperty(OWNER_NOT_FOUND), ownerPetId));
        }
        ownerRepository.updatePetDetails(ownerPetId, petName);
    }

    @Override
    public void deleteOwner(OwnerPetPrimaryKey ownerPetId) throws OwnerNotFoundException {
        Owner owner = ownerRepository.findOwner(ownerPetId);
        if (Objects.isNull(owner)) {
            throw new OwnerNotFoundException(String.format(PROPERTIES_CONFIG.getProperty(OWNER_NOT_FOUND), ownerPetId));
        }
        ownerRepository.deleteOwner(ownerPetId);
    }

    @Override
    public List<OwnerDTO> findAllOwners() {
        List<Owner> owners = ownerRepository.findAllOwners();
        return owners.stream()
                .map(MapperUtil::convertOwnerEntityToDto)
                .collect(Collectors.toList());
    }
}