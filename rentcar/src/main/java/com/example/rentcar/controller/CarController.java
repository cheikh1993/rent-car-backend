package com.example.rentcar.controller;

import com.example.rentcar.model.Car;
import com.example.rentcar.service.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
    @RequestMapping("/api/v1/car")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping("/add")
    public Car addCar(@RequestBody Car car) {
        return carService.add(car);
    }

    @GetMapping
    public ResponseEntity<List<Car>> getAllCars() {
        return carService.getAllCars();
    }
        @PutMapping("/update/{id}")
    public ResponseEntity<Car> updateCar( @PathVariable Long id, @RequestBody Car car) {
        car.setId(id);
        return carService.updateCar(car);
    }
    @DeleteMapping("/{id}")
    public void  deleteCar(@PathVariable Long id) {
         carService.deleteCarById(id);
    }

    @GetMapping("/{id}")
    public Optional<Car> getCarById(@PathVariable Long id) {
        return carService.findCarById(id);
    }


}
