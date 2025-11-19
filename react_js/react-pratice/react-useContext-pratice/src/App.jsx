import { createContext, useState } from 'react'

import './App.css'
import Child1 from './Components/Child1'


const Context = createContext()

function App() {
  const [count, setCount] = useState(0)

  

  return (
<>
     <Context.Provider  value={{count,setCount}}>
      <Child1/>
     </Context.Provider>
 </>
  )
}

export default App
export {Context}
