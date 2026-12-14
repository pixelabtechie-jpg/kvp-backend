package com.online.ecom.service.impl;


import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.online.ecom.dto.UserAddressDTO;
import com.online.ecom.model.UserAddress;
import com.online.ecom.repository.UserAddressRepository;
import com.online.ecom.serviceinterface.UserAddressService;

@Service
public class UserAddressServiceImpl implements UserAddressService {

    private final UserAddressRepository repository;

    public UserAddressServiceImpl(UserAddressRepository repository) {
        this.repository = repository;
    }

    private UserAddressDTO toDTO(UserAddress entity) {
        UserAddressDTO dto = new UserAddressDTO();
        dto.setId(entity.getId());
        dto.setUserId(entity.getUserId());
        dto.setAddressType(entity.getAddressType());
        dto.setStreet(entity.getStreet());
        dto.setCity(entity.getCity());
        dto.setState(entity.getState());
        dto.setCountry(entity.getCountry());
        dto.setPostalCode(entity.getPostalCode());
        dto.setActive(entity.isActive());
        return dto;
    }

    private UserAddress toEntity(UserAddressDTO dto) {
        UserAddress entity = new UserAddress();
        entity.setId(dto.getId());
        entity.setUserId(dto.getUserId());
        entity.setAddressType(dto.getAddressType());
        entity.setStreet(dto.getStreet());
        entity.setCity(dto.getCity());
        entity.setState(dto.getState());
        entity.setCountry(dto.getCountry());
        entity.setPostalCode(dto.getPostalCode());
        entity.setActive(dto.isActive());
        return entity;
    }
    
	private void updateEntity(UserAddress entity, UserAddressDTO dto) {
		entity.setAddressType(dto.getAddressType());
		entity.setStreet(dto.getStreet());
		entity.setCity(dto.getCity());
		entity.setState(dto.getState());
		entity.setCountry(dto.getCountry());
		entity.setPostalCode(dto.getPostalCode());
		entity.setActive(dto.isActive());
	}

    @Override
    public UserAddressDTO addAddress(UserAddressDTO dto) {
        UserAddress entity = toEntity(dto);

        // If active flag is true, reset other active addresses for this user
        if (entity.isActive()) {
            repository.findByUserId(dto.getUserId())
                      .forEach(addr -> {
                          addr.setActive(false);
                          repository.save(addr);
                      });
        }

        UserAddress saved = repository.save(entity);
        return toDTO(saved);
    }

    @Override
    public List<UserAddressDTO> getUserAddresses(UUID userId) {
        return repository.findByUserId(userId)
                         .stream()
                         .map(this::toDTO)
                         .toList();
    }

    @Override
    public UserAddressDTO setActiveAddress(UUID userId, String addressId) {
        repository.findByUserId(userId)
                  .forEach(addr -> {
                      addr.setActive(addr.getId().equals(addressId));
                      repository.save(addr);
                  });

        UserAddress active = repository.findById(addressId)
                                       .orElseThrow(() -> new RuntimeException("Address not found"));
        return toDTO(active);
    }

    @Override
    public void deleteAddress(String addressId) {
        repository.deleteById(addressId);
    }
    
    @Override public UserAddressDTO updateAddress(String addressId, UserAddressDTO dto) 
    { 
    	UserAddress entity = repository.findById(addressId) 
    		.orElseThrow(() -> new RuntimeException("Address not found")); 
    updateEntity(entity, dto); 
    // If active flag is true, reset other active addresses for this user 
	if (entity.isActive()) {
		repository.findByUserId(entity.getUserId()).forEach(addr -> {
			addr.setActive(addr.getId().equals(addressId));
			repository.save(addr);
		});
	}
	UserAddress saved = repository.save(entity);
	return toDTO(saved);
}
    
}

