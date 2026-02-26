import React from "react";
import Register from "./Register/Register";

function Home() {
      return (
            <div style={{ padding: "20px" }}>
                      <h1> Global Hackathon 2026</h1>     
                       <p>Build innovative solutions in 24 hours!</p>      
                       <button onClick={Register}>Register Now</button>   
                       <button>Login</button>   
             </div>  
             );
}

export default Home;