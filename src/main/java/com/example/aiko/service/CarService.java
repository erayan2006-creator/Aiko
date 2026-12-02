package com.example.aiko.service;

import com.example.aiko.dto.CarDto;
import com.example.aiko.model.Car;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CarService {
    List<CarDto> getAllCars();
    List<CarDto> findCarsBySearch(String word);
    CarDto getCar(int id);
    void updateCar(CarDto car);
    void addCar(CarDto carDto);
    void deleteCar(int id);
    List<Car> findCarsByYearAndColor(Integer year, String color);
    Page<Car> findAll(Pageable pageable);
}