package com.example.salon.review;

import com.example.salon.barber.Barber;
import com.example.salon.barber.BarberRepository;
import com.example.salon.user.User;
import com.example.salon.user.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final BarberRepository barberRepository;

    public ReviewService(
            ReviewRepository reviewRepository,
            UserRepository userRepository,
            BarberRepository barberRepository
    ) {

        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.barberRepository = barberRepository;
    }

    public Review addReview(
            String username,
            Long barberId,
            Integer rating,
            String comment
    ) {

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Barber barber = barberRepository
                .findById(barberId)
                .orElseThrow(() ->
                        new RuntimeException("Barber not found"));

        Review review = new Review();

        review.setUser(user);
        review.setBarber(barber);
        review.setRating(rating);
        review.setComment(comment);

        return reviewRepository.save(review);
    }
    public Review likeReview(Long reviewId){

        Review review =
                reviewRepository.findById(reviewId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Review not found"
                                )
                        );

        review.setLikes(
                review.getLikes() + 1
        );

        return reviewRepository.save(review);
    }
    public List<Review> getReviews(Long barberId) {

        return reviewRepository.findByBarberId(barberId);
    }
}