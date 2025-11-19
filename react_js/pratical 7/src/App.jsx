import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import Input_box from './Input_box'
import Event1 from './Event'

function App() {
  const [count, setCount] = useState(0)

  return (
    <div>
     
     <Input_box/>
     <Event1/>
    </div>
  )
}

export default App
