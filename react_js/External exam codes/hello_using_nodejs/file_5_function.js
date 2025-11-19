const fs= require('fs')

const data =fs.readFileSync("input.txt","utf-8")

console.log(data)

 fs.appendFile("input.txt","\n appended data",(err)=>{
    if(!err){
        console.log("appended")
    }
 })




fs.writeFileSync("input.txt","\n new data ")

// fs.renameSync("input.txt","newFile.txt")

// fs.unlinkSync('newFile.txt')