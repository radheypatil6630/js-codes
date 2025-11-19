import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import LoggedIn from './components/LoggedIn'
import Loggout from './components/Loggout'

function App() {
 const [isLoggedIn, setLoggedIn] = useState(1)



  return (
    <>
      <div>
        <a href="https://vite.dev" target="_blank">
          <img src={viteLogo} className="logo" alt="Vite logo" />
        </a>
        <a href="https://react.dev" target="_blank">
          <img src={reactLogo} className="logo react" alt="React logo" />
        </a>
      </div>
      <h1>Vite + React</h1>
       {
          isLoggedIn? <Loggout setLoggedIn={setLoggedIn}/> : <LoggedIn/>
       }
    </>
  )
}

export default App
