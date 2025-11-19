import { useState,useMemo } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'

function App() {
  const [count, setCount] = useState(0)
  const [input , setInput] = useState(0)

  function calculation(num){
    console.log("calculating...");
    for(let i = 0 ; i < 1000000000; i++){}

    return num *2
  }

  let calculation_value = useMemo(() => calculation(input),[input])

  return (
    <>
     <button onClick={()=>{setCount(count+1)}}>
      Increment count 
     </button>
     <div>
      count: {count}
     </div>

     <div>
      <input type ="number" placeholder='enter a number' value={calculation_value} onChange={(e)=>setInput(e.target.value)}/>
      calculation result : {calculation_value}
     </div>
    </>
  )
}

export default App
