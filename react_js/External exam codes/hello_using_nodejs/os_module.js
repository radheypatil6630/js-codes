// const os = require('os')

// console.log(os.platform())
// console.log(os.cpus())
// console.log(os.freemem())
// console.log(os.homedir())
// console.log(os.type())


const path = require("path");

console.log(path.basename("/user/local/test.txt"));
console.log(path.dirname("/user/local/test.txt"));
console.log(path.extname("file.html"));
console.log(path.join("folder",  "file.js"));
console.log(path.resolve("folder/file.txt"));
