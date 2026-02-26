import React from "react";
import "./Home.css";
import { Link, Links } from "react-router-dom";
const Home = () => {
  return (
    <div className="home">

      {/* Hero Section */}
      <section className="hero">
        <h1>National-Level Hackathon 2026</h1>
        <p>
          Innovate. Build. Compete. Transform Ideas into Impact.
        </p>
        <Link to="/reg">
        <a
        //   href="https://unstop.com/"
          target="_blank"
          rel="noopener noreferrer"
          className="register-btn"
        >
          Register Now
        </a>
        </Link>
      </section>

      {/* About Section */}
      <section className="about">
        <h2>About The Hackathon</h2>
        <p>
          The National-Level Hackathon 2026 is a premier innovation challenge
          bringing together talented students, developers, designers, and
          innovators from across the country. Participants will solve real-world
          problems, collaborate in teams, and build impactful solutions within
          a competitive environment.
        </p>
      </section>

      {/* Features Section */}
      <section className="features">
        <h2>Why Participate?</h2>

        <div className="feature-cards">
          <div className="feature-card">
            <h3>🚀 Innovation</h3>
            <p>Work on cutting-edge technologies and real-world problems.</p>
          </div>

          <div className="feature-card">
            <h3>🏆 Recognition</h3>
            <p>Win national recognition, certificates, and exciting prizes.</p>
          </div>

          <div className="feature-card">
            <h3>🤝 Networking</h3>
            <p>Connect with mentors, judges, and industry professionals.</p>
          </div>

          <div className="feature-card">
            <h3>💡 Learning</h3>
            <p>Enhance your skills through collaboration and mentorship.</p>
          </div>
        </div>
      </section>

    </div>
  );
};

export default Home;