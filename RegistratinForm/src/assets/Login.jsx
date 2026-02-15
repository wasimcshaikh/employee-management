import React, { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

const Login = () => {

  const navigate = useNavigate();

  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");

  const handleLogin = async (e) => {
    e.preventDefault();
    setError("");

    try {
      const response = await axios.post(
        "http://localhost:8080/register/login",
        {
          username: username,
          password: password
        }
      );

      alert(response.data);
      navigate("/home");

    } catch (err) {
      if (err.response && err.response.data) {
        setError(err.response.data);
      } else {
        setError("Server error");
      }
    }
  };

  return (
   <div className="min-h-screen flex items-center justify-center bg-gray-100">
  <form
    onSubmit={handleLogin}
    className="bg-white p-8 rounded-lg shadow-md w-80"
  >
    <h2 className="text-2xl font-semibold text-center mb-6">
      Login
    </h2>

    {error && (
      <p className="text-red-500 text-sm text-center mb-4">
        {error}
      </p>
    )}

    <input
      type="text"
      placeholder="Username"
      value={username}
      onChange={(e) => setUsername(e.target.value)}
      className="w-full px-3 py-2 mb-4 border rounded focus:outline-none focus:ring-2 focus:ring-blue-400"
    />

    <input
      type="password"
      placeholder="Password"
      value={password}
      onChange={(e) => setPassword(e.target.value)}
      className="w-full px-3 py-2 mb-4 border rounded focus:outline-none focus:ring-2 focus:ring-blue-400"
    />

    <button
      type="submit"
      className="w-full bg-blue-600 text-white py-2 rounded hover:bg-blue-700 transition"
    >
      Login
    </button>

    <p className="text-sm text-center mt-4">
      Don’t have an account?
      <span
        className="text-blue-600 cursor-pointer ml-1 hover:underline"
        onClick={() => navigate("/register")}
      >
        Sign Up
      </span>
    </p>
  </form>
</div>

  );
};

export default Login;
