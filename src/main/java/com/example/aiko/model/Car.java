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
    private static Integer idAdd = 4;
    private String model;
    private String color;
    private double engine;
    private int year;
    private String akpp;
    @ManyToMany
    private List<City> cities;
    @JoinTable(
            name = "cars_cities",
            joinColumns = @JoinColumn(name = "car_id"),
            inverseJoinColumns = @JoinColumn(name = "cities_id")
    )
    @ManyToOne
    @JoinColumn(name = "id")
    private City city;
    @Getter
    private static List<Car> cars = new ArrayList<>();
    public static void addCar(Car car) {
        car.setId(idAdd);
        idAdd++;
        cars.add(car);
    }

    public static void updateCar(Car car) {

        for(Car carFromBase: cars){
            if(Objects.equals(carFromBase.getId(), car.getId())){
                carFromBase.setAkpp(car.getAkpp());
                carFromBase.setColor(car.getColor());
                carFromBase.setYear(car.getYear());
                carFromBase.setEngine(car.getEngine());
                carFromBase.setModel(car.getModel());
                carFromBase.setCity(car.getCity());
            }
        }

    }

    public static void deleteCar(Integer id) {
        cars.removeIf(st -> Objects.equals(st.getId(), id));
    }
    public static Car getCarById(int id){
        return cars.stream().filter(st -> st.getId()==id).findFirst().orElseThrow();
    }
}