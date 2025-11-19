const express = require('express')

const app = express()

app.get('/',(req,res)=>{
    console.log('url :',req.url)
    console.log('method :',req.method)
    console.log('headers :',req.headers)
    console.log('protocol :',req.protocol)
    console.log('path :',req.path)

}).listen(3000,()=>{
    console.log("server is running");
})