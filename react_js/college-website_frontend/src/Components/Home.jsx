import React from 'react'

const Home = () => {
  return (
    <div className='min h-screen bg-green-300' >

<marquee behavior="scroll" direction="left" className="bg-red-500 mb-3">
      <h4 className='font-bold'>Welcome to DYP college</h4>
      </marquee>

      <h1 className='font-bold text-center  mb-3'>Dr D.Y.Patil College of Engineering kolhapur</h1>
     
      <marquee behavior="scroll" direction="left" className="bg-green-500">
      <h4 className='font-bold'>Admission Open</h4>
      </marquee>
      <img className=' w-full h-4/6 mb-4' src="https://cache.careers360.mobi/media/colleges/reviews/2021/6/1/161645/IMG-20191109-WA0015.jpg" alt="College image"></img>

{/* Achievements */}
      <span className='mb-3'>
        <h2 className='font-bold w-full text-center bg-pink-500'>Achievements</h2>
        <div className='flex'>
        <img className='w-3/6 m-1' src='https://coek.dypgroup.edu.in/wp-content/uploads/2017/06/WhatsApp-Image-2024-06-13-at-12.13.51-1.jpeg'></img>

        <img className='w-3/6 m-1' src='https://coek.dypgroup.edu.in/wp-content/uploads/2017/06/WhatsApp-Image-2024-06-13-at-12.13.51-1.jpeg'></img>
        </div>
      </span>

      {/* //Department */}
      <div className='mb-10'>
        <h2 className='font-bold w-full text-center bg-pink-500'>Departments</h2>
        <div className='flex'>
        <img className='w-3/6 m-1' src='https://coek.dypgroup.edu.in/wp-content/uploads/2017/06/WhatsApp-Image-2024-06-13-at-12.13.51-1.jpeg'></img>

        <img className='w-3/6 m-1' src='https://coek.dypgroup.edu.in/wp-content/uploads/2017/06/WhatsApp-Image-2024-06-13-at-12.13.51-1.jpeg'></img>
        </div>
      </div>
    </div>
  )
}

export default Home
