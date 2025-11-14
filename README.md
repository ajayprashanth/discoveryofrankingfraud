# Ranking Fraud Detection for Mobile Apps

Detects fraudulent ranking manipulation in mobile apps using review patterns and anomaly detection.

## Features
- Review burst detection
- Rating spike analysis
- Duplicate user detection
- Anomaly scoring with Isolation Forest
- Visualization of fraud scores

## How to Run
```bash
mvn clean compile exec:java -Dexec.mainClass=com.fraud.App
Dataset
Place your CSV in src/main/resources/sample_data.csv with columns:
app_id, review_text, rating, date (yyyy-MM-dd), user_id
```bash
mvn clean compile exec:java -Dexec.mainClass=com.fraud.App
mvn package
java -jar target/ranking-fraud-detection-1.0.0-jar-with-dependencies.jar
