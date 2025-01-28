import logo from './logo.svg';
import './App.css';
import Navbar from './components/Navbar/Navbar.jsx';
import Hero from './components/Hero/Hero.jsx';
import Skills from './components/Skills/Skills.jsx';
import Project from './components/Projects/Project.jsx';
import ContactMe from './components/ContactMe/ContactMe.jsx';
import Footer from './components/Footer/Footer.jsx';
import WorkExperience from './components/WorkExperience/WorkExperience.jsx';
// import { Route, Routes } from 'react-router-dom';

function App() {
  return (
    <>

      <Navbar />
      <div className="container">
      
      <Hero />
      <Skills />
      <Project/>
      <WorkExperience />
      <ContactMe />
      </div>
      <Footer/>
    </>
  

  );
}

export default App;
