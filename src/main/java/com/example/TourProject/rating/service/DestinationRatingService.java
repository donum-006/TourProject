package com.example.TourProject.rating.service;

import com.example.TourProject.rating.dmo.DestinationRating;
import com.example.TourProject.rating.dto.RatingRequestDTO;
import com.example.TourProject.rating.dto.RatingReviewDTO;
import com.example.TourProject.rating.dto.RatingSummaryDTO;
import com.example.TourProject.rating.repository.DestinationRatingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DestinationRatingService {

    private final DestinationRatingRepository repository;

    public DestinationRatingService(DestinationRatingRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public RatingSummaryDTO getSummary(Long destinationId, Long currentUserId) {
        Double avg = repository.findAverageStars(destinationId);
        long count = repository.countByDestination(destinationId);
        double roundedAvg = Math.round((avg == null ? 0.0 : avg) * 10.0) / 10.0;

        int userRating = 0;
        String userComment = "";
        if (currentUserId != null) {
            var existing = repository.findByDestinationIdAndUserId(destinationId, currentUserId);
            if (existing.isPresent()) {
                userRating = existing.get().getStars();
                userComment = existing.get().getComment() == null ? "" : existing.get().getComment();
            }
        }

        List<RatingReviewDTO> reviews = repository.findByDestinationIdOrderByUpdatedAtDesc(destinationId)
                .stream()
                .map(r -> new RatingReviewDTO(
                        r.getId(),
                        r.getUserId(),
                        r.getStars(),
                        r.getComment() == null ? "" : r.getComment(),
                        r.getUpdatedAt()
                ))
                .toList();

        return new RatingSummaryDTO(destinationId, roundedAvg, count, userRating, userComment, reviews);
    }

    @Transactional
    public RatingSummaryDTO upsertRating(Long destinationId, Long currentUserId, RatingRequestDTO request) {
        if (currentUserId == null) {
            throw new IllegalStateException("Authentication required to submit a rating");
        }
        if (request == null || request.stars() == null || request.stars() < 1 || request.stars() > 5) {
            throw new IllegalArgumentException("Rating stars must be between 1 and 5");
        }

        String trimmedComment = request.comment() == null ? null : request.comment().trim();
        if (trimmedComment != null && trimmedComment.isEmpty()) {
            trimmedComment = null;
        }

        DestinationRating rating = repository.findByDestinationIdAndUserId(destinationId, currentUserId)
                .orElseGet(() -> {
                    DestinationRating created = new DestinationRating();
                    created.setDestinationId(destinationId);
                    created.setUserId(currentUserId);
                    return created;
                });

        rating.setStars(request.stars());
        rating.setComment(trimmedComment);
        repository.save(rating);

        return getSummary(destinationId, currentUserId);
    }
}