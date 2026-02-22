import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { GoogleLogin } from '@react-oauth/google';
import API from "../services/api";

export default function Register() {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);
  const nav = useNavigate();

  const handleRegister = async () => {
    if (!name || !email || !password) {
      return setError("Please fill in all fields.");
    }
    setError("");
    setLoading(true);

    try {
      // Assuming your backend supports {name, email, password}
      await API.post("/users/register", { name, email, password });
      // You can auto-login the user here or redirect them to login. We'll navigate back to login.
      alert("Registration successful! Please sign in.");
      nav("/");
    } catch (err) {
      setError(err.response?.data?.message || "Registration failed. This email may already exist.");
    } finally {
      setLoading(false);
    }
  };

  const handleGoogleSuccess = async (credentialResponse) => {
    try {
      setLoading(true);
      setError("");
      // Using the same endpoint as login, assuming the backend creates the user if they don't exist
      const res = await API.post("/users/google-login", {
        token: credentialResponse.credential
      });
      localStorage.setItem("token", res.data);
      nav("/dashboard");
    } catch (err) {
      setError(err.response?.data?.message || "Google Signup failed.");
    } finally {
      setLoading(false);
    }
  };

  const handleGoogleError = () => {
    setError("Google Signup was unsuccessful. Please try again.");
  };

  return (
    <div className="bg-light min-vh-100 d-flex align-items-center justify-content-center">
      <div className="card shadow-sm border-0 rounded-4 p-4 p-md-5 w-100" style={{ maxWidth: '450px' }}>
        <div className="text-center mb-4">
          <h2 className="fw-bold text-primary mb-2">Create Account</h2>
          <p className="text-muted">Start tracking your LeetCode journey</p>
        </div>

        {error && <div className="alert alert-danger py-2">{error}</div>}

        <div className="mb-3">
          <label className="form-label text-muted small fw-medium">Full Name</label>
          <input
            type="text"
            className="form-control form-control-lg bg-light border-0"
            placeholder="John Doe"
            value={name}
            onChange={e => setName(e.target.value)}
          />
        </div>

        <div className="mb-3">
          <label className="form-label text-muted small fw-medium">Email Address</label>
          <input
            type="email"
            className="form-control form-control-lg bg-light border-0"
            placeholder="name@example.com"
            value={email}
            onChange={e => setEmail(e.target.value)}
          />
        </div>

        <div className="mb-4">
          <label className="form-label text-muted small fw-medium">Password</label>
          <input
            type="password"
            className="form-control form-control-lg bg-light border-0"
            placeholder="••••••••"
            value={password}
            onChange={e => setPassword(e.target.value)}
          />
        </div>

        <button className="btn btn-primary w-100 py-2 mb-3 fw-bold shadow-sm" onClick={handleRegister} disabled={loading}>
          {loading ? "Creating Account..." : "Sign Up"}
        </button>

        <div className="d-flex align-items-center mb-3">
          <hr className="flex-grow-1" />
          <span className="px-3 text-muted small">OR</span>
          <hr className="flex-grow-1" />
        </div>

        <div className="d-flex justify-content-center mb-4">
          <GoogleLogin
            onSuccess={handleGoogleSuccess}
            onError={handleGoogleError}
            useOneTap
            shape="rectangular"
            theme="outline"
            text="signup_with"
            size="large"
          />
        </div>

        <p className="text-center text-muted mb-0">
          Already have an account? <Link to="/" className="fw-semibold text-decoration-none">Sign In</Link>
        </p>
      </div>
    </div>
  );
}