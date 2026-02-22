import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { GoogleLogin } from '@react-oauth/google';
import API from "../services/api";

export default function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);
  const nav = useNavigate();

  const login = async () => {
    // Basic validation
    if (!email || !password) {
      return setError("Please fill in all fields.");
    }
    setError(""); // Clear previous errors
    setLoading(true);

    try {
      const res = await API.post("/users/login", { email, password });
      localStorage.setItem("token", res.data);
      nav("/dashboard");
    } catch (err) {
      setError(err.response?.data?.message || "Login failed. Please check your credentials.");
    } finally {
      setLoading(false);
    }
  };

  const handleGoogleSuccess = async (credentialResponse) => {
    try {
      setLoading(true);
      setError("");
      // Send the Google JWT to your backend
      const res = await API.post("/users/google-login", {
        token: credentialResponse.credential
      });
      localStorage.setItem("token", res.data);
      nav("/dashboard");
    } catch (err) {
      setError(err.response?.data?.message || "Google Login failed.");
    } finally {
      setLoading(false);
    }
  };

  const handleGoogleError = () => {
    setError("Google Login was unsuccessful. Please try again.");
  };

  return (
    <div className="bg-light min-vh-100 d-flex align-items-center justify-content-center">
      <div className="card shadow-sm border-0 rounded-4 p-4 p-md-5 w-100" style={{ maxWidth: '450px' }}>
        <div className="text-center mb-4">
          <h2 className="fw-bold text-primary mb-2">Welcome Back</h2>
          <p className="text-muted">Sign in to your Tracker account</p>
        </div>

        {error && <div className="alert alert-danger py-2">{error}</div>}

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

        <button className="btn btn-primary w-100 py-2 mb-3 fw-bold shadow-sm" onClick={login} disabled={loading}>
          {loading ? "Signing In..." : "Sign In"}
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
            text="signin_with"
            size="large"
          />
        </div>

        <p className="text-center text-muted mb-0">
          New user? <Link to="/register" className="fw-semibold text-decoration-none">Create an account</Link>
        </p>
      </div>
    </div>
  );
}