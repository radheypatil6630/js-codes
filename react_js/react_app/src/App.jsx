import React, { useState } from 'react'
import Nav from './Nav.jsx'

const App = () => {
  var [a, b] = useState(69);
  return (
    <div className='w-full h-screen bg-zinc-500'>
      {/* <h1>{a}</h1>
      <button onClick={() => b(70)} className='w-24 h-20 bg-green-500'>click</button> */}

      <Nav naam= {a}/>
    </div>
  )
}

export default App
