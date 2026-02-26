import React from "react";
import "./Dashboard.css";

const Dashboard = () => {
  const blogs = [
    {
      id: 1,
      title: "Welcome to National Hackathon 2026",
      author: "Organizer Team",
      content:
        "We are excited to launch the National Level Hackathon Platform. Participants from across the country can compete, collaborate, and innovate.",
      createdAt: "26 Feb 2026",
    },
    {
      id: 2,
      title: "Registration Guidelines",
      author: "Admin",
      content:
        "All participants must complete their profiles before submission. Make sure your email is verified.",
      createdAt: "25 Feb 2026",
    },
    {
      id: 3,
      title: "Mentor Session Announcement",
      author: "Mentor Panel",
      content:
        "A live mentor guidance session will be conducted this Saturday at 5 PM.",
      createdAt: "24 Feb 2026",
    },
    {
      id: 4,
      title: "Submission Deadline",
      author: "Organizer",
      content:
        "The final project submission deadline is March 10, 2026. Late submissions will not be accepted.",
      createdAt: "23 Feb 2026",
    },
    {
      id: 5,
      title: "Judging Criteria",
      author: "Judging Panel",
      content:
        "Projects will be evaluated based on innovation, feasibility, scalability, and presentation.",
      createdAt: "22 Feb 2026",
    },
  ];

  return (
    <div className="dashboard">
      <header className="dashboard-header">
        <h1>Hackathon Dashboard</h1>
      </header>

      <div className="blog-scroll-area">
        {blogs.map((blog) => (
          <div key={blog.id} className="blog-card">
            <h2>{blog.title}</h2>
            <p className="author">By {blog.author}</p>
            <p className="content">{blog.content}</p>
            <p className="date">{blog.createdAt}</p>
          </div>
        ))}
      </div>
    </div>
  );
};

export default Dashboard;