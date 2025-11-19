import React from 'react'
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';
import { faGoogle, faFacebook, faYoutube } from '@fortawesome/free-brands-svg-icons';


const About = () => {
  return (
    <div className='bg-green-300 flex flex-col '>
      <img className='w-3/6 flex rounded-md justify-center align-middle mt-10 mb-4 mx-auto' src="https://t3.ftcdn.net/jpg/04/89/02/32/360_F_489023259_gvp2sBFJvvVo4Pce7aTo1lw4eME1pbVi.jpg"/>

      <h3>Lorem ipsum, dolor sit amet consectetur adipisicing elit. In accusantium, fugiat repudiandae culpa tempore suscipit quae, modi recusandae quos exercitationem dolorem excepturi veniam autem eum assumenda provident quas dolores illum! Doloribus perspiciatis numquam voluptatibus nisi maiores dicta ex libero officia maxime voluptatum odio ipsa, aperiam ea reprehenderit repellat, enim ullam quos, sequi veniam. Sapiente voluptatem voluptates quod esse inventore ab iusto nihil nulla ex distinctio sunt necessitatibus laborum vel quisquam eveniet doloremque, molestiae aperiam tempore, accusantium, cumque mollitia quo quia nesciunt quos! Quia eaque magni impedit repellendus sapiente veniam unde iusto enim dicta nam. Maiores mollitia alias omnis dolorem assumenda!

</h3>
<span className=' flex flex-col justify-between'>
  <div className='bg-pink-400 font-bold text-center'> Find us on</div>
  <div className='flex flex-col justify-between bg-violet-300'>
    <img className='justify-center w-1/6  align-middle  m-auto mt-4 mb-3' src='http://coat.dypgroup.edu.in/wp-content/uploads/2017/11/dy-logo.png'></img>
    
    
    <div className='h-10 bg-red-400 flex items-center justify-around'>
      <a href="https://www.google.com/" target="_blank" rel="noopener noreferrer">
        <FontAwesomeIcon icon={faGoogle} size="2x" />
      </a>
      <a href="https://facebook.com/" target="_blank" rel="noopener noreferrer">
        <FontAwesomeIcon icon={faFacebook} size="2x" />
      </a>
      <a href="https://www.youtube.com/" target="_blank" rel="noopener noreferrer">
        <FontAwesomeIcon icon={faYoutube} size="2x" />
      </a>
    </div>
  </div>
</span>
    </div>
  )
}

export default About
