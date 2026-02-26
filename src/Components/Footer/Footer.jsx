import React from "react";
import "./Footer.css";

const Footer = () => {
  return (
    <footer className="footer">
      <div className="footer-container">
        
        {/* Left Section */}
        <div className="footer-section">
          <h2>Hackathon Platform</h2>
          <p>
            A National Level Hackathon Management Platform 
            built with React, Spring Boot & MySQL.
            Smart, centralized and AI-enabled.
          </p>
        </div>

        {/* Middle Section */}
        <div className="footer-section">
          <h3>Quick Links</h3>
          <ul>
            <li><a href="/">Home</a></li>
            <li><a href="/about">About</a></li>
            <li><a href="/registration">Registration</a></li>
            <li><a href="/login">Login</a></li>
          </ul>
        </div>

        {/* Right Section */}
        <div className="footer-section">
          <h3>Contact Us</h3>
          <p>Email: support@hackathonplatform.com</p>
          <p>Phone: +91 98765 43210</p>

          <div className="social-icons">
            <a href="#">🌐</a>
            <a href="#">📘</a>
            <a href="#">🐦</a>
            <a href="#">💼</a>
          </div>
        </div>

      </div>

      <div className="footer-bottom">
        © {new Date().getFullYear()} Hackathon Platform | All Rights Reserved
      </div>
    </footer>
  );
};

export default Footer;