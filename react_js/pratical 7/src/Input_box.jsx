import React, { useState } from 'react';
import { Box, TextField, Typography, Paper } from '@mui/material';

function Input_box() {
  const [val, setVal] = useState("Hello React");

  return (
    <Box
      sx={{
        display: 'flex',
        justifyContent: 'center',
        alignItems: 'center',
        height: '100vh',
        background: 'linear-gradient(135deg, #8e24aa, #ba68c8)',
      }}
    >
      <Paper elevation={6} sx={{ padding: 4, borderRadius: 3, textAlign: 'center' }}>
        <Typography variant="h6" sx={{ mb: 2, color: '#6a1b9a' }}>
          Type Something 👇
        </Typography>
        <TextField
          label="Your Input"
          variant="outlined"
          value={val}
          onChange={(e) => setVal(e.target.value)}
          fullWidth
          sx={{
            '& .MuiOutlinedInput-root': {
              borderRadius: 2,
            },
          }}
        />
        <Typography variant="subtitle1" sx={{ mt: 2 }}>
          You typed: <b>{val}</b>
        </Typography>
      </Paper>
    </Box>
  );
}

export default Input_box;
