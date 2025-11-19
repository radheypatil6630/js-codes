import React from 'react'
import { useEffect } from 'react'

const Type2 = (props) => {


    useEffect(
        ()=>{
            alert("type2 submitted")
        },[]
    )
  return (
    <div>
        <h3>Count is  :{props.count}</h3>
        <button onClick={()=>{props.setCount(props.count+1)}}>Click me </button>
      
    </div>
  )
}

export default Type2
