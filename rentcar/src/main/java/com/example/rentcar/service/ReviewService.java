package com.example.rentcar.service;

import com.example.rentcar.model.Review;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ReviewService {
   ResponseEntity<Review> createReview(Review review);

    Review updateReview(Review review);
    ResponseEntity<Review> getReviewById(Long id);
    void deleteReviewById(Long id);
   ResponseEntity<List<Review>> getAllReviews();

   List<Review> findByCarId(Long carId);

}
