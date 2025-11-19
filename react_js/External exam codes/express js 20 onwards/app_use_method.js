const express = require("express");
const app = express();

app.use(express.json());

// Global middleware
app.use((req, res, next) => {
    console.log("Global Middleware →", req.method, req.url);
    next();
});

// Route-specific middleware
const checkAuth = (req, res, next) => {
    if (req.query.key === "123") next();
    else res.send("Access Denied: Missing key");
};

app.get("/", (req, res) => {
    res.send("Home Route: app.use() demonstration");
});

app.get("/secure", checkAuth, (req, res) => {
    res.send(`
        <style>
            h1 {
                color: red;
                cursor: pointer;
                transition: 0.3s;
            }
            h1:hover {
                color: blue;
                font-size: 30px;
            }
        </style>

        <h1>Secure Route Access Granted!</h1>
    `);
});

// POST example
app.post("/data", (req, res) => {
    res.send("Received JSON: " + JSON.stringify(req.body));
});

app.listen(2000, () => console.log("Server running on 3000"));
