package com.magaza.magaza.service;

import com.magaza.magaza.model.Review;
import com.magaza.magaza.repository.InMemoryDataStore;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {
    private final InMemoryDataStore dataStore;

    public ReviewService(InMemoryDataStore dataStore) {
        this.dataStore = dataStore;
    }

    public List<Review> getReviewsForToy(Long toyId) {
        return dataStore.getReviews().stream()
                .filter(r -> r.getToyId().equals(toyId))
                .collect(Collectors.toList());
    }

    public double getAverageRatingForToy(Long toyId) {
        List<Review> reviews = getReviewsForToy(toyId);
        if (reviews.isEmpty()) {
            return 0.0;
        }
        return reviews.stream().mapToInt(Review::getRating).average().orElse(0.0);
    }

    public void addReview(Review review) {
        review.setId(dataStore.nextReviewId());
        review.setDate(LocalDate.now());
        dataStore.getReviews().add(review);
    }
}
