package com.example.aiko.dto;

import com.example.aiko.model.City;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CarDto {
    private Integer id;
    private String model;
    private String color;
    private double engine;
    private int year;
    private String akpp;
    private City city;
    private List<City> cities;
}