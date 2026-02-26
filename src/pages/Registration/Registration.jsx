import React, { useState } from "react";
import "./Registration.css";

function Registration() {
  const [formData, setFormData] = useState({
    fullName: "",
    email: "",
    phone: "",
    password: "",
    role: "PARTICIPANT",
  });

  const [message, setMessage] = useState("");

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();

    if (!formData.fullName || !formData.email || !formData.password) {
      setMessage("Please fill all required fields!");
      return;
    }

    setMessage("Registration Successful!");
  };

  return (
    <div className="container">
      <div className="overlay">

        <div className="left-section">
          <h1>Hackathon Platform</h1>
          <p>
            Join as Organizer, Judge, Mentor or Participant and build the future.
          </p>
        </div>

        <div className="right-section">
          <form className="form" onSubmit={handleSubmit}>
            <h2>Create Account</h2>

            <input
              type="text"
              name="fullName"
              placeholder="Full Name"
              value={formData.fullName}
              onChange={handleChange}
              required
            />

            <input
              type="email"
              name="email"
              placeholder="Email (Unique)"
              value={formData.email}
              onChange={handleChange}
              required
            />

            <input
              type="text"
              name="phone"
              placeholder="Phone (Optional)"
              value={formData.phone}
              onChange={handleChange}
            />

            <input
              type="password"
              name="password"
              placeholder="Password"
              value={formData.password}
              onChange={handleChange}
              required
            />

            <select
              name="role"
              value={formData.role}
              onChange={handleChange}
            >
              <option value="ORGANIZER">ORGANIZER</option>
              <option value="JUDGE">JUDGE</option>
              <option value="MENTOR">MENTOR</option>
              <option value="PARTICIPANT">PARTICIPANT</option>
            </select>

            <button type="submit">Register</button>

            {message && <p className="message">{message}</p>}
          </form>
        </div>

      </div>
    </div>
  );
}

export default Registration;