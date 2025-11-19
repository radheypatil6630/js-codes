import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import Counter from './component/Counter'

function App() {
  const [count, setCount] = useState(0)

  return (
    <>
    
      <div className="container">
      <Counter  name="Radhey">
        <h1>Counter Component</h1>
        <p>This is a simple counter component that increments the count when the button is clicked.</p>
      </Counter>
      </div>  
    </>
  )
}

export default App
