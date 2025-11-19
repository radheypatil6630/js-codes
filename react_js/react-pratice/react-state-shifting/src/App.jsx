import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import Card from './components/Card'
import './App.css'

function App() {
  const [isActive, setIsActive] = useState(0)

  return (
    <div>

      <Card title="Card 1" isActive={isActive === 0} onShow={() => setIsActive(0)} color="gray">
        
        <p>Lorem ipsum dolor sit, amet consectetur adipisicing elit. Ab libero eius neque quibusdam sapiente similique veniam exercitationem iure! Molestias autem exercitationem cumque adipisci earum placeat hic accusantium esse dignissimos eligendi?
        </p>
      </Card>

      <Card title="Card 2" isActive={isActive === 1} onShow={() => setIsActive(1)} color="orange">
        
        <p>Consectetur adipisicing elit. Doloribus, voluptatum! Quisquam, cumque. Doloremque, voluptatibus. Quos, doloribus. Voluptas, asperiores. Doloribus, voluptatibus. Quos, doloribus. Voluptas, asperiores.</p>
      </Card>
    </div>
  )
}

export default App
