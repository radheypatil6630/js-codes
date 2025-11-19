import React from 'react'
import { useEffect,useState } from 'react'


const Variation5 = () => {

    const[count,setCount] = useState(0)

    useEffect(()=>{
        alert("count is updated ");

        return ()=>{
            alert("count is unmounted (changed previous one)");
        }
    },[count])
    
  

  return (
    <div>
      <button onClick={()=>{setCount(count+1)}}> Update Count</button>
      <h1>Count is : {count}</h1>
    </div>
  )
}

export default Variation5
