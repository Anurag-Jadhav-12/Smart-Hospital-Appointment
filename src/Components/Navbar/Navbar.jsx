import React, { useState } from "react";
import "./Navbar.css";
import { Link, Links } from "react-router-dom";

const Navbar = () => {
  const [menuOpen, setMenuOpen] = useState(false);

  return (
    <nav className="navbar">
      <div className="logo">Hackathon Platform</div>

      <div className={`nav-links ${menuOpen ? "active" : ""}`}>
        <Link to={"/"}><a >Home</a></Link>
        <Link to={"/deshboard"}><a >DashBoard</a></Link>
        <Link to="/reg"><a href="/registration">Registration</a></Link>
        <Link to={"/login"}><a  className="login-btn">Login</a></Link>
      </div>

      <div 
        className="menu-icon"
        onClick={() => setMenuOpen(!menuOpen)}
      >
        ☰
      </div>
    </nav>
  );
};

export default Navbar;