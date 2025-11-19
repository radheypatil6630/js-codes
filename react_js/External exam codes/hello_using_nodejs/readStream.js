const stream = require("fs")

const reader= stream.createReadStream('streamFile.txt')

reader.on("data",(chunk)=>{
    console.log("chunk ",chunk.toString());
})