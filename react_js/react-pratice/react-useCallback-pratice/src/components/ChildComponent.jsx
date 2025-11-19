import React from 'react'

const ChildComponent = React.memo(
    //with React.memo  it will not re-render if props are same  (not for function)
    (props) => {
    console.log("Child Component Rendered")
  return (
    <div>
      <button onClick={props.handleClick}>
        {props.buttonName}
      </button>
    </div>
  )
}

)


// without React.memo it will re-render every time parent component re-renders
// const ChildComponent = 
//     (props) => {
//     console.log("Child Component Rendered")
//   return (
//     <div>
//       <button onClick={props.handleClick}>
//         {props.buttonName}
//       </button>
//     </div>
//   )
// }


export default ChildComponent
