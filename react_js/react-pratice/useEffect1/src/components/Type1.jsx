import React from 'react'
import { useEffect,useState } from 'react'

const Type1 = () => {

    const [count,setCount]  = useState(1)

    useEffect(() =>{
        alert("Type 1 submitted")
    })

  return (
    <div>
      <button  onClick={()=>{setCount(count+1)}}>Click me</button>
    </div>
  )
}

export default Type1
