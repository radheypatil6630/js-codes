const express = require('express');
const app = express();
const port = 3000;


const connectDB = require('./db');
app.use(express.json());
connectDB();



const userApiRouter = require('./routes/userApi');

app.use('/api',userApiRouter);

app.get('/',(req,res)=>{
    res.send('Hello World!');
})

app.listen(port,()=>{
    console.log(`Server running on http://localhost:${port}`);
})

