const fs = require('fs');



fs.appendFile("input.txt", "new data updated", (err) => {
    if (err) {
        console.log(err);
    } else {
        console.log(fs.readFileSync("input.txt","utf-8"))
    }
});

fs.writeFile("input.txt","old data cleared and this is new updated data ",(err,data)=>{
    if(err){
        console.log(err);
    }else{
        console.log(data)
    }
})

fs.readFile("input.txt","utf-8",(err,data)=>{
    if(err){
        console.log(err)
    }else{
        console.log("data "+data)
    }
})