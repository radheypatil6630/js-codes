const express = require('express')
const router = express.Router()


const auth = function(request,response,next){
    console.log("auth middleware called");
    
    request.user = {userId : 1 , role:"student"};

    if(request.user){
        next();
    }else{
        response.json({
            success:false,
            message:"user not authorized"
        })
    }
}

const isStudent = function(request,response,next){
    console.log("isStudent middleware called");
    if(request.user.role === "student"){
        next();
    }else{
        response.status(403).send("Access denied, not a student");
    }
}

const isAdmin = function(request,response,next){
    console.log("isAdmin middleware called");   
    if(request.user.role === "admin"){
        next();
    }else{
        response.status(403).send("Access denied, not an admin");
    }
}

router.get('/student',auth,isStudent,(request,response)=>{
    response.send("Welcome Student");
})

router.get('/admin',auth,isAdmin,(request,response)=>{
    response.send("Welcome Admin");
})

module.exports = router;