import React, { useState } from "react";
import {
  Box,
  TextField,
  Button,
  Typography,
  Paper,
  Link,
  CssBaseline,
  ThemeProvider,
  createTheme,
} from "@mui/material";
import SearchAppBar from "./components/SearchAppBar";

const theme = createTheme({
  palette: {
    primary: {
      main: "#1976d2", 
    },
    secondary: {
      main: "#f50057", 
    },
  },
  shape: {
    borderRadius: 12,
  },
});

export default function App() {
  const [formData, setFormData] = useState({
    email: "",
    password: "",
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    console.log("Login Data:", formData);

  };

  return (
    <ThemeProvider theme={theme}>
      <CssBaseline />
      <SearchAppBar/>
      <Box
        sx={{
          width: "100%",
          minHeight: "100vh",
          display: "flex",
          justifyContent: "center",
          alignItems: "center",
          background: "linear-gradient(135deg, #6a11cb 0%, #2575fc 100%)",
          p: 2,
        }}
      >
        <Paper
          elevation={6}
          sx={{
            p: 4,
            width: "100%",
            maxWidth: 400,
            textAlign: "center",
            borderRadius: 4,
          }}
        >
          <Typography variant="h4" gutterBottom fontWeight="bold">
            Welcome Back
          </Typography>
          <Typography variant="body2" color="text.secondary" mb={3}>
            Please login to continue
          </Typography>

          <form onSubmit={handleSubmit}>
            <TextField
              fullWidth
              margin="normal"
              label="Email Address"
              name="email"
              type="email"
              value={formData.email}
              onChange={handleChange}
              required
            />
            <TextField
              fullWidth
              margin="normal"
              label="Password"
              name="password"
              type="password"
              value={formData.password}
              onChange={handleChange}
              required
            />

            <Box textAlign="right" mt={1} mb={2}>
              <Link href="#" variant="body2" underline="hover">
                Forgot password?
              </Link>
            </Box>

            <Button
              type="submit"
              fullWidth
              variant="contained"
              size="large"
              sx={{ mt: 1 }}
            >
              Login
            </Button>
          </form>

          <Typography variant="body2" mt={3}>
            Don’t have an account?{" "}
            <Link href="#" underline="hover">
              Sign up
            </Link>
          </Typography>
        </Paper>
      </Box>
    </ThemeProvider>
  );
}
