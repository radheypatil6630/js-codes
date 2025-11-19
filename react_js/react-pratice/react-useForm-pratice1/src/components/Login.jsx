import React from 'react'
import { useForm } from 'react-hook-form'


const Login = () => {

  const { register, handleSubmit, formState: { errors, isSubmitting } } = useForm();

  async function submitData(data) {

    console.log(data);

    await new Promise((resolve) => { setTimeout(resolve, 5000) });


  }


  return (
    <div>
      <form onSubmit={handleSubmit(submitData)}>
        <div >
          <label>UserName</label>
          <input  {...register("username", { required: { value: true, message: "username must be required" } })}></input>
          {errors.username && <p style={{color:"red"}}>{errors.username.message}</p>}
        </div>

        <div>
          <label>Password</label>
          <input  {...register("password", { required: true })}></input>
        </div>

        <div>
          <input type='submit' disabled={isSubmitting}
            value={isSubmitting ? "submitted" : "submit"} />
        </div>
      </form>
    </div>
  )
}

export default Login
