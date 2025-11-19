import React from 'react'
import { useEffect,useState } from 'react'

const Variation3 = () => {

    const[count , setCount] = useState(0);

    useEffect(()=>{
        alert(`count is updated ${count}`);
    },[count])

  return (
    <div>
      <button onClick={()=>{
        setCount(count+1)
      }}>Update Count</button>

      <h1>count is : {count}</h1>
    </div>
  )
}

export default Variation3
