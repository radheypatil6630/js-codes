import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import Register_Class_Component from './components/Register_Class_Component'
import Register_function_Component from './components/Register_function_Component'

function App() {
  const [count, setCount] = useState(0)

  return (
    <>
    {/* <Register_Class_Component/> */}
    <Register_function_Component/>
    </>
  )
}

export default App
