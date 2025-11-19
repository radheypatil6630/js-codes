import React from 'react'
import { useEffect } from 'react'

const Type5 = ({count,setCount}) => {

    useEffect(()=>{
        alert("count is "+count)

        return()=>{
            alert("Cleanup for count is ")
        }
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

export default Type5
