package com.example.aiko.service.impl;

import com.example.aiko.model.CarOwner;
import com.example.aiko.model.Permission;
import com.example.aiko.repository.CarOwnerRepository;
import com.example.aiko.repository.PermissionRepository;
import com.example.aiko.service.CarOwnerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class CarOwnerServiceImpl implements CarOwnerService {
    private final CarOwnerRepository carOwnerRepository;
    private final PermissionRepository permissionRepository;

    @Override
    public CarOwner getCurrentUser() {
        return (CarOwner) Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication().getPrincipal());
    }

    @Override
    public void addCarOwner(CarOwner carOwner, String rePassword) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        CarOwner carOwnerFromBase = carOwnerRepository.findCarOwnerByName(carOwner.getName());
        if (carOwnerFromBase!=null){return;}
        if(!carOwner.getPassword().equals(rePassword)){return;}
        carOwner.setPassword(passwordEncoder.encode(rePassword));
        Permission permission = permissionRepository.getStandartPermission();
        carOwner.setPermissions(List.of(permission));
        carOwnerRepository.save(carOwner);
    }

    @Override
    public CarOwner getCarOwnerByName(String name) {
        return carOwnerRepository.findCarOwnerByName(name);
    }
}
