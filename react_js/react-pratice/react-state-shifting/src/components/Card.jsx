import React from 'react'
import './Card.css'

const Card = (props) => {
  return (
    <div >
        <div >
            <h1>{props.title}</h1>
  {props.isActive ? (
      <p style={{backgroundColor:props.color}}>{props.children}</p>
  ) : (
      <button onClick={props.onShow}>show data</button>
  )}

        </div>
    </div>
  )
}

export default Card
