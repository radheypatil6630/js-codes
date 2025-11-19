const express = require('express');
const app = express();
const port = 3000;

/* middleware function
  request -> logging  -> auth -> validate -> response

  until response is not specified or res.send() not called or request and response will not be completed
  so next() is used to move to next middleware function  other wise it will be stuck
  */

//   const loggingMiddleware = function(request,response,next){
//     console.log("logging middleware called");
//     next();
// }
// app.use(loggingMiddleware)

// const authMiddleware = function(request,response,next){
//     console.log("auth middleware called");
//     next();
// }
// app.use(authMiddleware)

// const validateMiddleware = function(req,res,next){
//     console.log("validate middleware called");
//     // res.send("response from validate middleware");
//     next();
// }
// app.use(validateMiddleware)

// app.get('/',(req,res)=>{
//     res.send("Hello from express");
// })


//routes access code 

const router = require('./routes/api');

app.use('/api',router);

app.listen(port,()=>{
    console.log(`server is running at http://localhost:${port}`);
})