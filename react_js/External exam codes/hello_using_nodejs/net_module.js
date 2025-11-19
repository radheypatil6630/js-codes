const net = require('net')

const server = net.createServer((socket)=>{
    console.log("remote addr "+socket.remoteAddress )
    console.log("Bytes written "+socket.bytesWritten)
    // console.log("Bytes written "+socket.on("data"))
    console.log("Bytes write "+socket.write("hello from server"))
     console.log("Bytes written "+socket.bytesWritten)
    console.log("Bytes read "+socket.bytesRead)
    
    socket.end()
})

server.listen(3000,()=>{
console.log("server created ")
})