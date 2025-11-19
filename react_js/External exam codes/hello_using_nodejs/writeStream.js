const stream = require('fs')


const writer = stream.createWriteStream('streamFile.txt');

writer.write("this is line 1 \n")
writer.write("this is line 2 \n")

writer.end()

