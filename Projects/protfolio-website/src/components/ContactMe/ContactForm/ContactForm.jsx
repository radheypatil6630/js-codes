import React from 'react'
import './ContactForm.css'

const ContactForm = () => {
  return (
    <div className='contact-form-content'>
     <form>
        <div className='name-container'>
            <input type='text'name='firstname' placeholder='First Name' />
            <input type='text' placeholder='Last Name' name='lastname'/>
            </div>
            
            <input type='text' placeholder='email' name='Email'/>
            <textarea type="text" name="messsage" placeholder='Message' rows={3}/>

            <button >Send</button>
        </form> 
    </div>
  )
}


export default ContactForm
