# Placement & DSA Tracker - Frontend

This is the React frontend for the Placement & DSA Tracker application. It offers a clean, responsive, and modern dashboard to log into your account, track your Data Structures and Algorithms topic coverage, and visualize your LeetCode progress.

## Features
- **Modern Dashboard**: Built with React and Bootstrap for a responsive and intuitive UI.
- **Google Authentication**: Seamless one-click login powered by `@react-oauth/google`.
- **LeetCode Stats Visualization**: Real-time integration with your LeetCode profile directly on your dashboard.
- **Progress tracking**: Log your accuracy, questions attempted, and correct answers per DSA topic. Includes dynamic progress bars and charts.
- **Data Visualization**: Integrated `react-chartjs-2` to map your accuracy trends across different topics visibly.

## Tech Stack
- **Framework**: React 19 + Vite
- **Styling**: Vanilla CSS & Bootstrap 5
- **Routing**: React Router DOM (v7)
- **HTTP Client**: Axios
- **Charts**: Chart.js

## Getting Started

### Prerequisites
- Node.js installed (v18+ recommended)
- The accompanying Spring Boot backend running locally on `http://localhost:8080`

### Installation
1. Clone the repository and navigate to the project directory.
2. Install the necessary NPM packages:
   ```bash
   npm install
   ```

### Running the Application
To start the Vite development server, run:

```bash
npm run dev
```

The application will be available at `http://localhost:5173`. Make sure your backend server is also running so that API calls (login, topics, LeetCode data) resolve successfully.

## Application Structure
- `/src/pages/Login.jsx`: Standard and Google OAuth login view.
- `/src/pages/Register.jsx`: New user registration.
- `/src/pages/Dashboard.jsx`: Main interface containing the topic tracker table, accuracy charts, and live LeetCode statistics widget.
- `/src/services/api.js`: Axios interceptor configured to easily attach JWT tokens to backend requests.
