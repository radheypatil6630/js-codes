import React from 'react'
import { useEffect,useState } from 'react'

const Variation1 = () => {

    const[count,setCount]= useState(0)

    useEffect(()=>{
        alert("useEffect called every time ");
    })
    
  return (
    <div>
      <button onClick={()=>setCount(count+1)}>Click me </button>
    </div>
  )
}

export default Variation1
