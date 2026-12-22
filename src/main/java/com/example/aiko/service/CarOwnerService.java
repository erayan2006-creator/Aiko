package com.example.aiko.service;

import com.example.aiko.model.CarOwner;
import org.springframework.stereotype.Service;

@Service
public interface CarOwnerService {
    CarOwner getCarOwnerByName(String name);
    CarOwner getCurrentUser();
    void addCarOwner(CarOwner carOwner, String rePassword);
}
