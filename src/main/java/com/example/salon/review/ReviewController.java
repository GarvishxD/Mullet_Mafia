package com.example.salon.review;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(
            ReviewService reviewService
    ) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public Review addReview(
            @RequestBody ReviewRequest request
    ) {

        return reviewService.addReview(
                request.username,
                request.barberId,
                request.rating,
                request.comment
        );
    }
    @PutMapping("/{reviewId}/like")
    public Review likeReview(
            @PathVariable Long reviewId
    ){

        return reviewService.likeReview(
                reviewId
        );
    }
    @GetMapping("/{barberId}")
    public List<Review> getReviews(
            @PathVariable Long barberId
    ) {

        return reviewService.getReviews(barberId);
    }

    public static class ReviewRequest {

        public String username;

        public Long barberId;

        public Integer rating;

        public String comment;
    }
}