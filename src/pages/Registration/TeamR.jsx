import React, { useState } from "react";
import "./TeamR.css";

const TeamRegistration = () => {
  const [formData, setFormData] = useState({
    teamName: "",
    leaderName: "",
    leaderPhone: "",
    leaderEmail: "",
    organization: "",
    members: [
      { name: "", phone: "", organization: "" },
      { name: "", phone: "", organization: "" },
      { name: "", phone: "", organization: "" },
    ],
  });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  const handleMemberChange = (index, e) => {
    const { name, value } = e.target;
    const updatedMembers = [...formData.members];
    updatedMembers[index][name] = value;

    setFormData({ ...formData, members: updatedMembers });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    console.log(formData);
    alert("Team Registered Successfully!");
  };

  return (
    <div className="registration-container" id="">
      <form className="registration-form" onSubmit={handleSubmit}>
        <h2>Hackathon Team Registration</h2>

        <h3>Team Details</h3>
        <input
          type="text"
          name="teamName"
          placeholder="Team Name"
          value={formData.teamName}
          onChange={handleChange}
          required
        />

        <h3>Team Leader Details</h3>
        <input
          type="text"
          name="leaderName"
          placeholder="Leader Name"
          value={formData.leaderName}
          onChange={handleChange}
          required
        />

        <input
          type="tel"
          name="leaderPhone"
          placeholder="Leader Phone Number"
          value={formData.leaderPhone}
          onChange={handleChange}
          required
        />

        <input
          type="email"
          name="leaderEmail"
          placeholder="Leader Email"
          value={formData.leaderEmail}
          onChange={handleChange}
          required
        />

        <input
          type="text"
          name="organization"
          placeholder="Organization / College Name"
          value={formData.organization}
          onChange={handleChange}
          required
        />

        <h3>Team Members (3 Members)</h3>

        {formData.members.map((member, index) => (
          <div key={index} className="member-section">
            <h4>Member {index + 2}</h4>

            <input
              type="text"
              name="name"
              placeholder="Member Name"
              value={member.name}
              onChange={(e) => handleMemberChange(index, e)}
              required
            />

            <input
              type="tel"
              name="phone"
              placeholder="Phone Number"
              value={member.phone}
              onChange={(e) => handleMemberChange(index, e)}
              required
            />

            <input
              type="text"
              name="organization"
              placeholder="Organization / College Name"
              value={member.organization}
              onChange={(e) => handleMemberChange(index, e)}
              required
            />
          </div>
        ))}

        <button type="submit">Register Team</button>
      </form>
    </div>
  );
};

export default TeamRegistration;