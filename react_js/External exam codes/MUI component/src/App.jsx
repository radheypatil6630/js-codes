import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import Mui_component from './components/Mui_component'

function App() {
  const [count, setCount] = useState(0)

  return (
    <>
      <Mui_component/>
  </>
  )
}

export default App
