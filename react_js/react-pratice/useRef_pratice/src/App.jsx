import { useState ,useRef} from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import Stack from '@mui/material/Stack';
import Button from '@mui/material/Button'

function App() {
  const [count, setCount] = useState(0)
  let counter = useRef(0)

  function startTimer(){
    counter.current = setInterval(()=>{
      setCount(count=> count+1)

    },1000)
  }

  function stopTimer(){
    clearInterval(counter.current)
   
    counter.current = 0
  }

  function resetTimer(){
    stopTimer()
    setCount(0);
  }

  return (
    <>
      <div>
        <a href="https://vite.dev" target="_blank">
          <img src={viteLogo} className="logo" alt="Vite logo" />
        </a>
        <a href="https://react.dev" target="_blank">
          <img src={reactLogo} className="logo react" alt="React logo" />
        </a>
      </div>
      <h1 style={{color: 'white'}}>Stop Watch</h1>
      <h2 style={{color: 'white'}}> Counter : {count}</h2>
      <Stack style={{ display:'flex',margin:0, justifyContent: 'center' ,padding:'1rem'}} direction="row" spacing={2}>
        <Button onClick={resetTimer} variant="contained" color="secondary">Reset</Button>
        <Button onClick ={startTimer}variant="contained" color="success">
          Start
        </Button>
        <Button onClick={stopTimer} variant="contained" color="error">
          Stop
        </Button>
      </Stack>
    </>
  )
}

export default App
