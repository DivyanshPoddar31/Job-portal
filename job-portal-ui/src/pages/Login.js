import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom'; // 🔴 1. Import useNavigate
import api from '../services/api';

const Login = () => {
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [errorMsg, setErrorMsg] = useState('');

    const navigate = useNavigate(); // 🔴 2. Initialize the navigator

    useEffect(() => {
        localStorage.removeItem('token');
    }, []);

    const handleLogin = async (e) => {
        e.preventDefault();
        try {
            const response = await api.post('/users/login', { email, password });
            localStorage.setItem('token', response.data);

            // 🔴 3. SUCCESS! Instantly transport the user to the dashboard
            navigate('/dashboard');

        } catch (error) {
            setErrorMsg('Error: ' + (error.response?.data?.error || 'Invalid credentials'));
        }
    };

    return (
        <div style={{ padding: '50px', maxWidth: '400px', margin: '0 auto', textAlign: 'center' }}>
            <h2>Login to JobDhundo</h2>
            <form onSubmit={handleLogin} style={{ display: 'flex', flexDirection: 'column', gap: '15px' }}>
                <input
                    type="email"
                    placeholder="Email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    required
                    style={{ padding: '10px' }}
                />
                <input
                    type="password"
                    placeholder="Password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    required
                    style={{ padding: '10px' }}
                />
                <button type="submit" style={{ padding: '10px', backgroundColor: '#007bff', color: 'white', border: 'none', cursor: 'pointer' }}>
                    Login
                </button>
            </form>
            {errorMsg && <p style={{ marginTop: '20px', fontWeight: 'bold', color: 'red' }}>{errorMsg}</p>}
        </div>
    );
};

export default Login;