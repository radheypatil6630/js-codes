import React from 'react'
import { BrowserRouter as Router, Routes, Route, Link, useNavigate } from 'react-router-dom'



const Nav = () => {
  const navigate=useNavigate();
  return (
    <navbar className='w-full h-8 text-2xl bg-violet-400 flex justify-between px-4 sticky top-0'>
      <p onClick={()=>{
        navigate("/")
      }} className='font-bold text-xl'>Home</p>

      <p onClick={()=>{
        navigate("/contact")
      }} className='font-bold text-xl'>Contact</p>

      <p onClick={()=>{
        navigate("/feedback")
      }} className='font-bold text-xl'>Feedback</p>

      <p onClick={()=>{
        navigate("/about")
      }} className='font-bold text-xl'>About</p>
    </navbar>
  )
}

export default Nav
