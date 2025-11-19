import React from 'react'
import { useEffect,useState } from 'react'

const Variation4 = () => {

    const[count , setCount] = useState(0)
    const[total,setTotal] = useState(1)

    useEffect(()=>{
        alert(`Updated count is : ${count} & total is : ${total}`)
    },[count, total])

     function handleCount() {
        setCount(count+1)
    }

    function handleTotal(){
        setTotal(total+1)
    }

    return (
    <div>
      <div>
        <button onClick={handleCount}>Update Count</button>
      <h2>Updated count : {count}</h2>
      </div>

      <div>
        <button onClick={handleTotal}>Update Total</button>
        <h2>Updated total : {total} </h2>
      </div>
    </div>
  )
}

export default Variation4
