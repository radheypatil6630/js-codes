const express = require('express');
const path = require('path');

const app = express();
app.use(express.json());

let names = []; // in-memory store

// Serve HTML
app.get('/', (req, res) => {
  res.sendFile(path.join(__dirname, 'index.html'));
});

// POST → Insert
app.post('/submit', (req, res) => {
  names.push(req.body.value);
  res.send("Inserted: " + req.body.value);
});

// GET → Show All
app.get('/getall', (req, res) => {
  res.json(names);
});

// PUT → Update value at index
app.put('/update', (req, res) => {
  const { index, value } = req.body;

  if (index >= 0 && index < names.length) {
    names[index] = value;
    res.send("Updated index " + index + " to: " + value);
  } else {
    res.send("Invalid index");
  }
});

app.listen(2000, () => {
  console.log('Server running at http://localhost:2000');
});
