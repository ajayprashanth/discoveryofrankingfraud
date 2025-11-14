package com.fraud.data;

import com.fraud.model.AppReview;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.Reader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DataLoader {

    public static List<AppReview> loadReviews(String filePath) throws Exception {
        List<AppReview> reviews = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        try (Reader reader = new FileReader(filePath);
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT
                     .withFirstRecordAsHeader()
                     .withIgnoreHeaderCase()
                     .withTrim())) {

            for (CSVRecord record : csvParser) {
                String appId = record.get("app_id");
                String reviewText = record.get("review_text");
                int rating = Integer.parseInt(record.get("rating"));
                LocalDate date = LocalDate.parse(record.get("date"), formatter);
                String userId = record.get("user_id");

                reviews.add(new AppReview(appId, reviewText, rating, date, userId));
            }
        }
        return reviews;
    }
}