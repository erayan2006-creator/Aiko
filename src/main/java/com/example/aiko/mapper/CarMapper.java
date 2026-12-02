package com.example.aiko.mapper;

import com.example.aiko.dto.CarDto;
import com.example.aiko.model.Car;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CarMapper {
    CarDto toDto(Car car);
    List<CarDto> toDtoList(List<Car> cars);
    Car toModel(CarDto carDto);
    List<Car> toModelList(List<CarDto> carDtos);
}
