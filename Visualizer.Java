package com.fraud.utils;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.util.List;

public class Visualizer {

    public static void plotFraudScores(List<Double> scores, List<String> appIds) {
        XYSeries series = new XYSeries("Anomaly Score");
        for (int i = 0; i < scores.size(); i++) {
            series.add(i, scores.get(i));
        }

        XYSeriesCollection dataset = new XYSeriesCollection(series);
        JFreeChart chart = ChartFactory.createXYLineChart(
                "Ranking Fraud Anomaly Scores",
                "App Index",
                "Anomaly Score (Lower = More Suspicious)",
                dataset,
                PlotOrientation.VERTICAL,
                true, true, false
        );

        JFrame frame = new JFrame("Fraud Detection Results");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new ChartPanel(chart));
        frame.pack();
        frame.setVisible(true);
    }
}