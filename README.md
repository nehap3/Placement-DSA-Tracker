# Placement & DSA Tracker - Backend

This is the Spring Boot backend for the Placement & DSA Tracker application. It provides RESTful APIs for user authentication, integrating with Google OAuth, storing user profiles, tracking coding progress (topics and questions), and fetching live LeetCode statistics via LeetCode's GraphQL API.

## Features
- **User Authentication**: Custom JWT-based authentication layered with Google OAuth login.
- **LeetCode Integration**: Connect your account to fetch your problem-solving stats directly from LeetCode.
- **Topic Tracking**: Log topics you've covered, track questions attempted vs. correct, and see calculated accuracy metrics.
- **REST APIs**: Clean, protected endpoints designed to serve the React frontend app.

## Tech Stack
- **Framework**: Spring Boot 3.x
- **Language**: Java 21
- **Database**: MySQL Server
- **Authentication**: JSON Web Tokens (JJWT library) & Google OAuth
- **Data Access**: Spring Data JPA / Hibernate

## Getting Started

### Prerequisites
- JDK 21 installed.
- MySQL installed and running locally.
- Maven installed (or use the provided Maven wrapper `mvnw`).

### Configuration
1. Open `src/main/resources/application.properties`.
2. Configure your MySQL database credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

### Running the Application
To run the server locally, navigate to the `tracker/tracker` directory and start it using Maven:

```bash
./mvnw spring-boot:run
```

The server will fire up and listen on `http://localhost:8080`.

## API Documentation
The backend serves several key endpoints under `/api`:
- **Auth**: `/api/users/register`, `/api/users/login`, `/api/users/google-login`
- **Profile**: `/api/users/profile`, `/api/users/link-leetcode`
- **Topics**: `/api/topics`, `/api/topics/user/{id}`
- **LeetCode Stats**: `/api/leetcode/{username}`

Note: Most endpoints (outside of login/register) require a valid `Bearer` token in the `Authorization` header.
