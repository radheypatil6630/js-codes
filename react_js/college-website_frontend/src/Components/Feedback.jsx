import React from 'react'

const Feedback = () => {
  return (
    <div className='flex min h-screen bg-green-300 h-full w-full align-middle justify-center'>
      <form className=' w-2/6 h-4/6 flex flex-col align-middle m-auto bg-red-500'>
          <h2 className='font-bold text-center p-3 text-4xl' >Feedback</h2>
          <span className='gap-4 flex flex-col h-3/6  w-full items-center self-center'>
          <input className='px-4 w-4/6  h-6 min h-3 align-middle  justify-items-center' placeholder='email'></input>
          <input type='textarea' className='px-4 w-4/6  h-2/6 align-middle  justify-items-center' placeholder='descriptionn'></input>
          </span>
          <button className='bg-blue-200 w-1/6 min-h-10 rounded-2xl text-center m-auto' name='submit'>submit</button>
      </form>
    </div>
  )
}

export default Feedback
