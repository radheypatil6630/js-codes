const express = require('express')

const app = express()

app.get('/',(req,res)=>{
    res.status(404)
    
     res.set("X-Custom-Header","demo")
    res.cookie('mycokkie','value123')
   
    res.type("json")
    res.send({message:"response object demo"})
}).listen(2000);