package com.example.rentcar.repository;

import com.example.rentcar.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long> {
    Car findByCategory(String category);
}
