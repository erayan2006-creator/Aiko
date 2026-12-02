package com.example.aiko.service.impl;
import com.example.aiko.dto.CarDto;
import com.example.aiko.mapper.CarMapper;
import com.example.aiko.model.Car;
import com.example.aiko.repository.CarRepository;
import com.example.aiko.service.CarService;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CarServiceImpl implements CarService {
    private final CarRepository carRepository;
    private final CarMapper carMapper;
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<CarDto> getAllCars() {
        return carMapper.toDtoList(carRepository.findAll(Sort.by(Sort.Direction.ASC, "id")));
    }

    @Override
    public List<CarDto> findCarsBySearch(String word) {
        return carMapper.toDtoList(carRepository.findCarsByWord(word));
    }

    @Override
    public CarDto getCar(int id) {
        return carMapper.toDto(carRepository.findById(id).get());
    }

    @Override
    public void updateCar(CarDto carDto) {
        carRepository.save(carMapper.toModel(carDto));
    }

    @Override
    public void addCar(CarDto carDto) {
        carRepository.save(carMapper.toModel(carDto));
    }

    @Override
    public void deleteCar(int id) {
        carRepository.deleteById(id);
    }

    public List<Car> findCarsByYearAndColor(Integer year, String color) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Car> query = cb.createQuery(Car.class);
        Root<Car> root = query.from(Car.class);
        List<Predicate> predicates = new ArrayList<>();
        if(year!=null){
            predicates.add(cb.equal(root.get("year"), year));
        }
        if (color!=null && !color.isEmpty()){
            predicates.add(cb.like(root.get("color"), color));
        }
        return entityManager.createQuery(query).getResultList();
    }

    @Override
    public Page<Car> findAll(Pageable pageable) {
        return carRepository.findAll(pageable);
    }
}