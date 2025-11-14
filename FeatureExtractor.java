package com.fraud.features;

import com.fraud.model.AppReview;
import weka.core.DenseInstance;
import weka.core.Instance;

import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

public class FeatureExtractor {

    public static List<double[]> extractFeatures(List<AppReview> reviews) {
        Map<String, List<AppReview>> appGroups = reviews.stream()
                .collect(Collectors.groupingBy(AppReview::getAppId));

        List<double[]> features = new ArrayList<>();

        for (Map.Entry<String, List<AppReview>> entry : appGroups.entrySet()) {
            String appId = entry.getKey();
            List<AppReview> appReviews = entry.getValue();

            double[] featureVector = new double[7];

            // 1. Rating burstiness (std dev of ratings over time)
            featureVector[0] = ratingBurstiness(appReviews);

            // 2. Review velocity (reviews per day)
            featureVector[1] = reviewVelocity(appReviews);

            // 3. Average rating
            featureVector[2] = appReviews.stream().mapToInt(AppReview::getRating).average().orElse(0);

            // 4. % of 5-star ratings
            long fiveStar = appReviews.stream().filter(r -> r.getRating() == 5).count();
            featureVector[3] = (double) fiveStar / appReviews.size();

            // 5. Duplicate user ratio
            featureVector[4] = duplicateUserRatio(appReviews);

            // 6. Review length variance
            featureVector[5] = reviewLengthVariance(appReviews);

            // 7. Time gap between first and last review (in days)
            featureVector[6] = timeSpan(appReviews);

            features.add(featureVector);
        }

        return features;
    }

    private static double ratingBurstiness(List<AppReview> reviews) {
        List<Double> ratings = reviews.stream()
                .sorted(Comparator.comparing(AppReview::getDate))
                .map(r -> (double) r.getRating())
                .collect(Collectors.toList());

        if (ratings.size() < 2) return 0;

        double mean = ratings.stream().mapToDouble(d -> d).average().orElse(0);
        double variance = ratings.stream().mapToDouble(d -> Math.pow(d - mean, 2)).average().orElse(0);
        return Math.sqrt(variance);
    }

    private static double reviewVelocity(List<AppReview> reviews) {
        if (reviews.size() < 2) return 0;
        LocalDate first = reviews.get(0).getDate();
        LocalDate last = reviews.get(reviews.size() - 1).getDate();
        long days = ChronoUnit.DAYS.between(first, last);
        return days == 0 ? reviews.size() : (double) reviews.size() / days;
    }

    private static double duplicateUserRatio(List<AppReview> reviews) {
        Set<String> uniqueUsers = new HashSet<>();
        Set<String> allUsers = new HashSet<>();
        for (AppReview r : reviews) {
            allUsers.add(r.getUserId());
            if (!uniqueUsers.add(r.getUserId())) {
                // duplicate
            }
        }
        return 1.0 - ((double) uniqueUsers.size() / reviews.size());
    }

    private static double reviewLengthVariance(List<AppReview> reviews) {
        List<Integer> lengths = reviews.stream()
                .map(r -> r.getReviewText().length())
                .collect(Collectors.toList());

        double mean = lengths.stream().mapToDouble(Integer::doubleValue).average().orElse(0);
        double variance = lengths.stream()
                .mapToDouble(l -> Math.pow(l - mean, 2))
                .average().orElse(0);
        return Math.sqrt(variance);
    }

    private static double timeSpan(List<AppReview> reviews) {
        if (reviews.size() < 2) return 0;
        LocalDate min = reviews.stream().map(AppReview::getDate).min(LocalDate::compareTo).get();
        LocalDate max = reviews.stream().map(AppReview::getDate).max(LocalDate::compareTo).get();
        return ChronoUnit.DAYS.between(min, max);
    }
}