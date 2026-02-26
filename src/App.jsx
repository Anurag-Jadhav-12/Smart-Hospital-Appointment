import React from "react";
import Registration from "./pages/Registration/Registration";
import Login from "./pages/login/login";
import Dashboard from "./Components/dashboard/dashboard";
import Navbar from "./Components/navbar/navbar";
import Home from "./Components/Home/Home";
import TeamRegistration from "./pages/Registration/TeamR";
import Footer from "./Components/Footer/Footer";
// import Registration from "./components/Registration";
import { BrowserRouter,Routes,Route } from 'react-router-dom'


function App() {
  return (
    <div>
       <BrowserRouter>

      <Navbar/>
      <Routes>
        <Route path="/login" element={<Login/>}></Route>
        <Route path="/deshboard"element={<Dashboard />}></Route>
        <Route path="/reg" element={<TeamRegistration/>}></Route>
        <Route path="/" element={<Home/>}></Route>
        <Route path=""></Route>

      </Routes>
      {/* <Home/> */}
      {/* <Registration/> */}
     
      {/* <Login/> */}
      <Footer/>
      </BrowserRouter>
    </div>
  )
  ;
}

export default App;