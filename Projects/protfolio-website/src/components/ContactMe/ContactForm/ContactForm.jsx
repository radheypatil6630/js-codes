import React, { useRef }  from 'react'
import './ContactForm.css'
import emailjs from '@emailjs/browser';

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
          console.log('SUCCESS!');
        },
        (error) => {
          console.log('FAILED...', error.text);
        },
      );
  };
  return (
    <div className='contact-form-content'>
     <form ref={form} onSubmit={sendEmail}>
        <div className='name-container'>
            <input type='text' name="user_name" placeholder='First Name' />
            {/* <input type='text' placeholder='Last Name' name='lastname'/> */}
            </div>
            
            <input type='text' placeholder='email' name="user_email"/>
            <textarea type="text"  name="message" placeholder='Message' rows={3}/>

            <button  type="submit" value="Send" >Send</button>
        </form> 
    </div>
  )
}


export default ContactForm
