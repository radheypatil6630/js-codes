import React from 'react'
import { useState } from 'react'
import './Counter.css'

const Counter = (props) => {
const [count,setCount]= useState(0)

  return (
    <div className='counter-container'>

        <h2>{props.name}'s Current counter is  {count}</h2>

        <p>{props.children}</p>
      <button className='btn' onClick={()=>{setCount(count+1)}} >Click me </button>
    </div>
  )
}

export default Counter
