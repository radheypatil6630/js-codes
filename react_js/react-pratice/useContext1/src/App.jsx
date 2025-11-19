import { useState,createContext } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import Child1 from './components/Child1'



  const Context = createContext();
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
      

      <Context.Provider value={{count,setCount}}>
        <Child1/>
      </Context.Provider>
    </>
  )
}

export default App
export {Context}
