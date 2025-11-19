import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import LoggedIn from './components/LoggedIn'
import Loggedout from './components/Loggedout'

function App() {
  const [isLoggedIn, setLoggedIn] = useState(1)

  if(!isLoggedIn){
    return (
      <LoggedIn/>
    )
  }

  else{
    return(
      <Loggedout/>
    )
  }
  
}

export default App
