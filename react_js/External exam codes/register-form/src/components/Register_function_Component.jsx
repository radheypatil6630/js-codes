import React from 'react'
import {useForm} from 'react-hook-form'
import styles from './../styles/Hello.module.css'

const Register_function_Component  = () => {

    const { register,handleSubmit,formState:{errors}} = useForm(); 

   const Submit=(e)=>{
       

        console.log(e);
    }


  return (
    <div>
        <form onSubmit={handleSubmit(Submit)}>
            <input className={styles.input} type="text" placeholder="Username" {...register(
                "username"  ,{
                    required:"username is required",minLength:6
                }
            )}/>  <p>{errors.username?.message}</p>
            <br />

            <input type="password" placeholder="Password" {...register("password",{
                required:"password is required"
            })}/><br />
            <input type="email" placeholder="Email" 
            {...register("email",{required:"email is required"})}/><br />
            <button type="submit">Register</button>
        </form>
      </div>
  )
}

export default Register_function_Component
