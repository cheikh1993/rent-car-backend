package com.example.rentcar.repository;

import com.example.rentcar.model.Car;
import com.example.rentcar.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByCarId(Long carId);

}
