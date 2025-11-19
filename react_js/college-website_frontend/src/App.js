import logo from './logo.svg';
import './App.css';
import { Route,BrowserRouter as Router,Routes } from 'react-router-dom';
import Nav from './Components/Nav';
import About from './Components/About'
import Contact from './Components/contact'
import Feedback from './Components/Feedback'
import  Home from './Components/Home'

function App() {
  return (
    <div className="bg-green-300 h-full" >
    <Router>
     <Nav/>
        <Routes>
            <Route path="/" element={<Home/>}/>
            <Route path="/about" element={<About />} />
            <Route path="/contact" element={<Contact />} />
            <Route path="/feedback" element={<Feedback />} />
        </Routes>
      </Router>
    
    </div>
  );
}

export default App;
