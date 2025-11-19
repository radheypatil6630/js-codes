import { useCallback, useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import ChildComponent from './components/ChildComponent'

function App() {
  const [count, setCount] = useState(0)
  // const handleClick = useCallback(() => {
  //   setCount(count + 1)
  // },[])           always print 1   due to []

   const handleClick = useCallback(() => {
    setCount(count + 1)
  },[count])


  return (
    <>
      <h1>Count : {count}</h1>
      <button onClick={handleClick}>Increment</button>
      <br>
      </br>
      <br></br>
      <ChildComponent buttonName="Click on Child Component"  handleClick={handleClick}/>

    </>
  )
}

export default App
