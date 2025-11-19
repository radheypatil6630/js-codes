const http = require("http")


const app = http.createServer((req,res)=>{
    res.writeHead(200,{"content-type":"text/plain"})//optional
    console.log("URL:", req.url);
  console.log("Method:", req.method);
 
  res.write(req.method)
    res.end("   hello")
});

app.listen(3000,()=>{
    console.log("server is running on localhost:3000")
})