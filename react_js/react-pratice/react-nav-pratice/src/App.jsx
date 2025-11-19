import { useState } from 'react'
import {BrowserRouter,createBrowserRouter, RouterProvider} from 'react-router-dom'
import './App.css'
import About from './components/About'
import Home from './components/Home'
import Profile from './components/Profile'
import Nav from './components/Nav'
import Notfound from './components/Notfound'
import Contact from './components/Contact'

function App() {
  const [count, setCount] = useState(0)

  const route =  createBrowserRouter(
   [
     {
      path:"/",
      element:<div>
        <Nav/>
        <Home/>
      </div>
        },{
      path:"/about",
            element:<div>
        <Nav/>
        <About/>
      </div>
    },{
      path:"/profile/:id",
            element:<div>
        <Nav/>
        <Profile/>
      </div>
    },{
      path:"/contact",
      element:<div>
        <Nav/>
        <Contact/>
      </div>
    },{
      path:"*",
      element:<Notfound/>
    }
  ]

  );

  return (
    <>
      
      <RouterProvider router={route}>
     <Nav/>
      </RouterProvider>
      
    </>
  )
}

export default App
