import React from 'react'

const Loggout = (props) => {
  return (
    <div>
      <p> you are now LoggedOut</p>
      <button onClick={()=>props.setLoggedIn(0)}>Login</button>
    </div>
  )
}

export default Loggout
