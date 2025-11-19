import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import Type1 from './components/Type1'
import Type2 from './components/Type2'
import Type3 from './components/Type3'
import Type4 from './components/Type4'
import Type5 from './components/Type5'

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
        {/* <Type1/> */}
        {/* <Type2 count={count} setCount={setCount}/> */}
        {/* <Type3 count={count} setCount={setCount}/> */}
        {/* <Type4 count={count} setCount={setCount}/> */}
        <Type5 count={count} setCount={setCount}/>
      </div>
    </>
  )
}

export default App
