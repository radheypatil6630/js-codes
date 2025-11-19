import React, { Component } from 'react'

export default class Register_Class_Component extends Component {

    constructor(){
        super();
        this.state={
            username:"",
            password:"",
            email:"",
        errors:{}
        };
    }

    handleInfo=(e)=>{
        this.setState({[e.target.name]:e.target.value})
    }
    handleSubmit=(e)=>{
        // alert("registration done ...!!!");
        e.preventDefault();
        let errors={}

        if(!this.state.username.trim() && !this.state.password && !this.state.email){
            alert("fill all the fields");
        }
        else if(this.state.username.length <3){
            alert("length must be greater than 3");
        }

        console.log("data : ",this.state);
    }


  render() {
    return (
      <div>
        <form onSubmit={this.handleSubmit}>
            <input type="text" placeholder="Username" name='username' onChange={this.handleInfo}/><br />
            <input type="password" placeholder="Password" name='password' onChange={this.handleInfo}/><br />
            <input type="email" placeholder="Email" name='email' onChange={this.handleInfo}/><br />
            <button type="submit" >Register</button>
        </form>
      </div>
    )
  }
}
