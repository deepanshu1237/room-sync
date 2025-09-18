package com.deepanshu.roomiefinder.repository;

import com.deepanshu.roomiefinder.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByReviewedId(Long userId);
}