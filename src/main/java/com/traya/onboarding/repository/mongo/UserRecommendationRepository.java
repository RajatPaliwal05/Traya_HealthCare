package com.traya.onboarding.repository.mongo;

import com.traya.onboarding.entity.UserRecommendation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface UserRecommendationRepository extends MongoRepository<UserRecommendation, String> {

    /**
     * Find recommendations by user and date range
     */
    List<UserRecommendation> findByUserIdAndGeneratedAtBetween(Long userId, LocalDateTime startDate, LocalDateTime endDate);

}
