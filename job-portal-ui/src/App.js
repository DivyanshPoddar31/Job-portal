import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import Welcome from './pages/Welcome';
import Login from './pages/Login';
import Register from './pages/Register';
import Dashboard from './pages/Dashboard';
import CreateJob from './pages/CreateJob'; // 🔴 1. Import the new page

function App() {
    return (
        <Router>
            {/* 🔴 2. The Navigation Bar */}
            <nav style={{ padding: '15px', backgroundColor: '#333', display: 'flex', gap: '20px', alignItems: 'center' }}>
                <h3 style={{ color: 'white', margin: 0, marginRight: 'auto' }}>JobDhundo</h3>
                <Link to="/dashboard" style={{ color: 'white', textDecoration: 'none' }}>Dashboard</Link>
                <Link to="/create-job" style={{ color: '#28a745', textDecoration: 'none', fontWeight: 'bold' }}>+ Post a Job</Link>
                <Link to="/login" style={{ color: '#ff4d4d', textDecoration: 'none' }}>Logout</Link>
            </nav>

            <Routes>
                <Route path="/" element={<Welcome />} />
                <Route path="/login" element={<Login />} />
                <Route path="/register" element={<Register />} />
                <Route path="/dashboard" element={<Dashboard />} />

                {/* 🔴 3. The new Route */}
                <Route path="/create-job" element={<CreateJob />} />
            </Routes>
        </Router>
    );
}

export default App;