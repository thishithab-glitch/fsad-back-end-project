# Database Design

## Main tables

- `users`: stores student/admin accounts
- `questions`: assessment questions
- `careers`: career master data
- `career_best_for`: categories linked to each career
- `career_skills`: skills linked to each career
- `assessment_attempts`: one submitted assessment by one user
- `assessment_answers`: each answer inside an attempt
- `category_scores`: computed score percentages by category
- `assessment_recommendations`: recommended careers stored for the attempt

## Relationship summary

- One user can submit many assessment attempts.
- One assessment attempt has many answers.
- One assessment attempt has many category scores.
- One assessment attempt has many recommendations.
- One career has many `bestFor` categories and many skills.

## Recommended MySQL database

```sql
CREATE DATABASE career_compass;
```

## MySQL connection

Use these properties in [application.properties](C:/Users/B Thishitha Chowdary/Desktop/fsad front end project/backend/src/main/resources/application.properties):

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/career_compass
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
```

## Why this schema fits your frontend

- `AuthPage` needs persistent users instead of browser-only login.
- `AssessmentPage` submits answers question-by-question and stores one attempt.
- `ResultsPage` reads saved scores and recommended careers.
- `AdminPage` manages question and career master data.
- `StudentDashboard` can show the latest saved result for the logged-in student.
