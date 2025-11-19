import React from 'react'
import { useEffect } from 'react'
import { useState } from 'react'

const Type3 = ({count, setCount}) => {

    const [total, setTotal] = useState(0)

    useEffect(()=>{
        alert("Count is "+count+ " and Total is "+ total)
    },[count,total])

    return (
        <div>
            <div>
                 <h3>Count is : {count}</h3>
                 <button onClick={()=>{setCount(count+1)}}>Increment Counter</button>
            </div>     

            <div>
                <h3>Total is : {total}</h3>
                <button onClick={()=>{setTotal(total+100)}}>Increment Total</button>
            </div>


        </div>
    )
}

export default Type3
