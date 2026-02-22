# Placement & DSA Tracker

This project is a full-stack Placement & DSA Tracker application consisting of:

- Spring Boot Backend (Java 21)
- React Frontend (Vite + React 19)
- MySQL Database

It allows users to log in using Google OAuth, track DSA topic progress, and visualize live LeetCode statistics.

------------------------------------------------------------
BACKEND (Spring Boot)
------------------------------------------------------------

Tech Stack:
- Spring Boot 3.x
- Java 21
- MySQL
- JWT Authentication
- Google OAuth
- Spring Data JPA / Hibernate

Features:
- User authentication (JWT + Google login)
- LeetCode integration via GraphQL
- Topic tracking with accuracy calculation
- REST APIs for frontend

Running Backend:

1. Configure `application.properties`
2. Run:

   ./mvnw spring-boot:run

Backend runs at:
http://localhost:8080


------------------------------------------------------------
FRONTEND (React + Vite)
------------------------------------------------------------

Tech Stack:
- React 19
- Vite
- Bootstrap 5
- Axios
- Chart.js

Features:
- Modern dashboard UI
- Google OAuth login
- LeetCode stats visualization
- Topic accuracy tracking with charts

Running Frontend:

1. Install dependencies:

   npm install

2. Start dev server:

   npm run dev

Frontend runs at:
http://localhost:5173


------------------------------------------------------------
API Endpoints (Backend)
------------------------------------------------------------

Auth:
- /api/users/register
- /api/users/login
- /api/users/google-login

Profile:
- /api/users/profile
- /api/users/link-leetcode

Topics:
- /api/topics
- /api/topics/user/{id}

LeetCode:
- /api/leetcode/{username}