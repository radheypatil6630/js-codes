import React from 'react'
import { useEffect,useState } from 'react'

const Variation2 = () => {

    const[count,setCount] = useState(0)

    useEffect(()=>{
        alert("I am calling at the starting only")
    },[])

  return (
    <div>
        <button onClick={()=>{setCount(count+1)}}>Update Here</button>
    </div>
  )
}

export default Variation2
