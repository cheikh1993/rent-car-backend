package com.example.rentcar.controller;

import com.example.rentcar.model.Review;
import com.example.rentcar.repository.ReviewRepository;
import com.example.rentcar.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/review")
public class ReviewController {

private  final ReviewService reviewService;
    public ReviewController(ReviewRepository reviewRepository, ReviewService reviewService) {
        this.reviewService = reviewService;
    }
    @GetMapping("/")
    public ResponseEntity<List<Review>> getReviews() {
        return reviewService.getAllReviews();
    }
    @PostMapping("/add")
    public ResponseEntity<Review> addReview(@RequestBody Review review) {
        return reviewService.createReview(review);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseEntity<Review>> getReviewById(@PathVariable("id") Long id) {
        ResponseEntity<Review> review = reviewService.getReviewById(id);
        return  ResponseEntity.ok(review);
    }

    @GetMapping("/car/{carId}")
    public   List<Review> getReviewByCarId(@PathVariable("carId") Long carId) {
        return  reviewService.findByCarId(carId);

    }

}
