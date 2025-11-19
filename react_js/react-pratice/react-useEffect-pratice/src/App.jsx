import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import Variation1 from './components/Variation1'
import Variation2 from './components/Variation2'
import Variation3 from './components/Variation3'
import Variation4 from './components/Variation4'
import Variation5 from './components/Variation5'

function App() {
  const [count, setCount] = useState(0)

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
      
      <div>
        {/* <Variation1/> */}
         {/* <Variation2/> */}
        {/* <Variation3/> */}
        {/* <Variation4/> */}
       <Variation5/>

      </div>
    </>
  )
}

export default App
