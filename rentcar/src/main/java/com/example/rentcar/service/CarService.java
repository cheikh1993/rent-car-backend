package com.example.rentcar.service;

import com.example.rentcar.model.Car;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface CarService {
    Car add (Car car);
    ResponseEntity<List<Car>> getAllCars();
   ResponseEntity<Car> getCarById(Long id);

     Optional<Car> findCarById(Long id);
   void deleteCarById(Long id);
   ResponseEntity<Car> updateCar(Car car);
   ResponseEntity<Car> findByCategory(String category);
}
