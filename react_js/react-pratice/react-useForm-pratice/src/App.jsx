import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import { useForm } from 'react-hook-form'
import './App.css'

function App() {


  const { register, handleSubmit, formState: { errors, isSubmitting }, watch } = useForm();

  async function onSubmit(data) {

    await new Promise((resolve) => { setTimeout(resolve, 3000) })
    console.log("submitted data : ");
    console.log(data);
  }

  return (
    <div className='container'>

<h1>Registration Form</h1>
      <form onSubmit={handleSubmit(onSubmit)}>

        <div>
          <label>Name &nbsp;</label>
          <input  {...register("firstName", {
            required: { value: true, message: "first name is required" },
            minLength: { value: 3, message: "first name must be at least 3 characters" },
            maxLength: { value: 6, message: "first name not greater than 6 characters" }
          })} />
          {errors.firstName && <p id='error'> {errors.firstName.message}</p>}
        </div>



        <div>
          <label>Email &nbsp;</label>
          <input type='email'  {...register("email", {
            required: { value: true, message: "email is required" }
          })} />
          {errors.email && <p id='error'>{errors.email.message}</p>}
        </div>

        <div>
          <label>Password  &nbsp;</label>
          <input type='password' {...register("password", {
            required: { value: true, message: "Password  is required" },
            minLength: { value: 6, message: "password length must be <= 6" }
          })} />
          {errors.password && <p id='error'>{errors.password.message}</p>}

        </div>
        <div>
          <label>Confirm Password  &nbsp;</label>
          <input type='password' {...register("confirmPassword", {
            required: { value: true, message: "confirm password is required" },
            validate: (value) =>
              value === watch("password") || "Passwords do not match"
          })}
          />
          {errors.confirmPassword && <p id='error'>{errors.confirmPassword.message}</p>}
        </div>

        <input type='submit' disabled={isSubmitting}
          value={isSubmitting ? "submitted" : "submit"} />
      </form>
    </div>
  )
}

export default App
