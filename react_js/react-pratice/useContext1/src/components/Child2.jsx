
import React, { useContext } from 'react'
import { Context } from '../App'
// import { Context } from '../App'

const Child2 = () => {

   
    const {count,setCount} = useContext(Context)
  return (
    <div>

        <h1>Hello</h1>
      <h1>Count is :{count}</h1>
      <button onClick={()=>{setCount(count+1)}}>Increment counter</button>
    </div>
  )
}

export default Child2
