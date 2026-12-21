package com.example.aiko.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
// @Data = @Getter, @Setter, @ToString, @EqualsAndHashCode и @RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "cars")
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String model;
    private String color;
    private double engine;
    private int year;
    private String akpp;
    @ManyToMany
    private List<City> cities;
    @ManyToOne
    private City city;
}