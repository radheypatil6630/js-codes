import React from 'react';
import Button from '@mui/material/Button';
import { Card, CardContent, Typography } from '@mui/material';
import CelebrationIcon from '@mui/icons-material/Celebration';

function Event() {
  const handler1 = () => {
    alert(" Button clicked!");
  };

  return (
    <div style={{
      display: 'flex',
      justifyContent: 'center',
      alignItems: 'center',
      height: '100vh',
      background: 'linear-gradient(135deg, #1976d2, #42a5f5)',
    }}>
      <Card sx={{ minWidth: 300, textAlign: 'center', borderRadius: 4, boxShadow: 4 }}>
        <CardContent>
          <CelebrationIcon sx={{ fontSize: 50, color: '#1976d2' }} />
          <Typography variant="h5" sx={{ marginBottom: 2 }}>
            Welcome to Event Zone 🎊
          </Typography>
          <Button
            variant="contained"
            color="secondary"
            onClick={handler1}
            sx={{
              textTransform: 'none',
              fontSize: '1rem',
              borderRadius: 2,
              paddingX: 3,
              paddingY: 1,
            }}
          >
            Click me
          </Button>
        </CardContent>
      </Card>
    </div>
  );
}

export default Event;
