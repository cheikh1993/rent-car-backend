package com.example.rentcar.service;

import com.example.rentcar.model.Review;
import com.example.rentcar.repository.ReviewRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImp implements ReviewService {
    private final ReviewRepository reviewRepository;

    public ReviewServiceImp(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Override
    public ResponseEntity<Review> createReview(Review review) {
        Review newReview = reviewRepository.save(review);
        return ResponseEntity.ok(newReview);
    }

    @Override
    public Review updateReview(Review review) {
        return null;
    }

    @Override
    public ResponseEntity<Review> getReviewById(Long id) {
        Review review = reviewRepository.findById(id).orElse(null);
        return ResponseEntity.ok(review);
    }

    @Override
    public void deleteReviewById(Long id) {

    }

    @Override
    public ResponseEntity<List<Review>> getAllReviews() {
        List<Review> reviews = reviewRepository.findAll();
        return ResponseEntity.ok(reviews);
    }

    @Override
    public List<Review> findByCarId(Long carId) {
        return reviewRepository.findByCarId(carId);

    }


}
