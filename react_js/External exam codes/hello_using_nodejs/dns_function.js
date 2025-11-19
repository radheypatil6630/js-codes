const dns  = require('dns')

dns.lookup("google.com",(err,address)=>{
    console.log("lookup "+address)
})

dns.resolve4("google.com",(err,address)=>{
    console.log("lookup "+address)
})


dns.reverse("8.8.8.8",(err,address)=>{
    console.log("lookup "+address)
})