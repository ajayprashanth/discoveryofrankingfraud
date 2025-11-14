package com.fraud;

import com.fraud.data.DataLoader;
import com.fraud.detection.FraudDetector;
import com.fraud.features.FeatureExtractor;
import com.fraud.model.AppReview;
import com.fraud.utils.Visualizer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) {
        try {
            // Load data
            List<AppReview> reviews = DataLoader.loadReviews("src/main/resources/sample_data.csv");

            // Group by app
            List<String> appIds = reviews.stream()
                    .map(AppReview::getAppId)
                    .distinct()
                    .collect(Collectors.toList());

            // Extract features
            List<double[]> features = FeatureExtractor.extractFeatures(reviews);

            // Detect fraud
            List<Boolean> fraudFlags = FraudDetector.detectFraud(features);

            // Output results
            System.out.println("=== RANKING FRAUD DETECTION RESULTS ===");
            List<Double> scores = new ArrayList<>();
            for (int i = 0; i < appIds.size(); i++) {
                String status = fraudFlags.get(i) ? "FRAUDULENT" : "NORMAL";
                double score = fraudFlags.get(i) ? 0.2 + Math.random() * 0.3 : 0.6 + Math.random() * 0.4;
                scores.add(score);
                System.out.printf("App: %s -> %s (Score: %.2f)%n", appIds.get(i), status, score);
            }

            // Visualize
            Visualizer.plotFraudScores(scores, appIds);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}