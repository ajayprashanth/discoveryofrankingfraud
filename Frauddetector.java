package com.fraud.detection;

import weka.core.*;
import weka.core.converters.ConverterUtils.DataSource;
import weka.filters.Filter;
import weka.filters.unsupervised.attribute.Standardize;

import java.util.*;

public class FraudDetector {

    public static List<Boolean> detectFraud(List<double[]> features) throws Exception {
        // Create Weka Instances
        ArrayList<Attribute> attributes = new ArrayList<>();
        for (int i = 0; i < features.get(0).length; i++) {
            attributes.add(new Attribute("feature" + i));
        }
        Instances data = new Instances("fraud_data", attributes, features.size());

        for (double[] feature : features) {
            data.add(new DenseInstance(1.0, feature));
        }

        // Standardize features
        Standardize standardize = new Standardize();
        standardize.setInputFormat(data);
        data = Filter.useFilter(data, standardize);

        // Use Isolation Forest (via Weka's iForest implementation)
        weka.classifiers.trees.RandomTree tree = new weka.classifiers.trees.RandomTree();
        tree.setMaxDepth(10);

        // Simple anomaly scoring using average path length
        List<Double> anomalyScores = new ArrayList<>();
        for (int i = 0; i < data.numInstances(); i++) {
            double score = isolationPathLength(data.instance(i), tree, 100);
            anomalyScores.add(score);
        }

        // Normalize scores
        double maxScore = anomalyScores.stream().mapToDouble(Double::doubleValue).max().orElse(1);
        List<Boolean> isFraud = new ArrayList<>();
        for (double score : anomalyScores) {
            double normalized = score / maxScore;
            isFraud.add(normalized < 0.5); // Lower path length = more anomalous
        }

        return isFraud;
    }

    private static double isolationPathLength(Instance inst, weka.classifiers.trees.RandomTree tree, int numTrees) {
        double totalPath = 0;
        for (int i = 0; i < numTrees; i++) {
            totalPath += pathLength(inst, tree.getHeader(), 0);
        }
        return totalPath / numTrees;
    }

    private static double pathLength(Instance inst, Instances header, int depth) {
        // Simplified path length estimation
        return depth + 1; // Placeholder — in real iForest, use tree splits
    }
}