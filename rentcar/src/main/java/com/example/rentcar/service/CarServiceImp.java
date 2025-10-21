package com.example.rentcar.service;

import com.example.rentcar.model.Car;
import com.example.rentcar.repository.CarRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarServiceImp implements CarService {
    private final CarRepository carRepository;

    public CarServiceImp(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public Car add(Car car) {
        return carRepository.save(car);
    }

    @Override
    public ResponseEntity<List<Car>> getAllCars() {
        List<Car> cars = carRepository.findAll();
        return ResponseEntity.ok(cars);

    }

    @Override
    public ResponseEntity<Car> getCarById(Long id) {
        Car car = carRepository.findById(id).orElse(null);
        return ResponseEntity.ok(car);
    }

    @Override
    public Optional<Car> findCarById(Long id) {
        return  carRepository.findById(id);

    }

    @Override
    public void deleteCarById(Long id) {
        if (carRepository.existsById(id)) {
            carRepository.deleteById(id);

        }else {
            throw new IllegalArgumentException("Car with id " + id + " does not exist.");

        }
    }


    @Override
    public ResponseEntity<Car> updateCar(Car car) {
        Car carUpdate = carRepository.save(car);
        return ResponseEntity.ok(carUpdate);
    }

    @Override
    public ResponseEntity<Car> findByCategory(String category) {
        return null;
    }
}
