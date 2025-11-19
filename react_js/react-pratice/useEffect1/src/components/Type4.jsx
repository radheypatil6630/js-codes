import React from 'react'
import { useEffect } from 'react'

const Type4 = ({count,setCount}) => {

    useEffect(()=>{
        alert("count is "+count)
    },[count])

  return (
    <div>
      <h1>Count is : {count}</h1>
      <button onClick={()=>{
        setCount(count+1)
      }}>Increment Count</button>
    </div>
  )
}

export default Type4
