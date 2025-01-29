import React, { useRef }  from 'react'
import './ContactForm.css'
import emailjs from '@emailjs/browser';
// import { toast } from 'react-toastify';
// import 'react-toastify/dist/ReactToastify.css';

const ContactForm = () => {
  const form = useRef();

  const sendEmail = (e) => {
    e.preventDefault();

    emailjs
      .sendForm('service_drtfgan', 'template_7x3olgf', form.current, {
        publicKey: 'RvUvumI65-1i8d7I5',
      })
      .then(
        () => {
          
          alert('Email sent successfully!');
          console.log('SUCCESS!');
        },
        (error) => {
         alert('Failed to send email. Please try again later.');
          console.log('FAILED...', error.text);
        },
      );
  };
  return (
    <div className='contact-form-content'>
     <form ref={form} onSubmit={sendEmail}>
        <div className='name-container'>
            <input type='text' name="user_name" placeholder='First Name' required />
            </div>
            
            <input type='email' placeholder='email' name="user_email" required/>
            <textarea type="text"  name="message" placeholder='Message' rows={3} required/>

            <button  type="submit" value="Send" >Send</button>
        </form> 

        
    </div>
  )
}


export default ContactForm
