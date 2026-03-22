import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import api from '../services/api';

const Register = () => {
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const [role, setRole] = useState('SEEKER'); // Default to Seeker
    const [message, setMessage] = useState('');

    const navigate = useNavigate();

    const handleRegister = async (e) => {
        e.preventDefault();
        try {
            // Send the exact JSON structure your Spring Boot DTO expects
            await api.post('/users/register', { email, password, role });

            setMessage('Registration successful! Redirecting to login...');

            // Wait 2 seconds so they can read the message, then send them to login
            setTimeout(() => {
                navigate('/login');
            }, 2000);

        } catch (error) {
            setMessage('Error: ' + (error.response?.data?.message || 'Registration failed. Email might already exist.'));
        }
    };

    return (
        <div style={{ padding: '50px', maxWidth: '400px', margin: '0 auto', textAlign: 'center', fontFamily: 'Arial' }}>
            <h2>Join JobDhundo</h2>
            <form onSubmit={handleRegister} style={{ display: 'flex', flexDirection: 'column', gap: '15px' }}>
                <input
                    type="email"
                    placeholder="Email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    required
                    style={{ padding: '10px', borderRadius: '5px', border: '1px solid #ccc' }}
                />
                <input
                    type="password"
                    placeholder="Password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    required
                    style={{ padding: '10px', borderRadius: '5px', border: '1px solid #ccc' }}
                />

                {/* Dropdown for Role Selection */}
                <select
                    value={role}
                    onChange={(e) => setRole(e.target.value)}
                    style={{ padding: '10px', borderRadius: '5px', border: '1px solid #ccc' }}
                >
                    <option value="SEEKER">I am looking for a job (Seeker)</option>
                    <option value="EMPLOYER">I want to hire (Employer)</option>
                </select>

                <button type="submit" style={{ padding: '12px', backgroundColor: '#28a745', color: 'white', border: 'none', borderRadius: '5px', cursor: 'pointer', fontSize: '1rem', fontWeight: 'bold' }}>
                    Register
                </button>
            </form>

            {message && (
                <p style={{ marginTop: '20px', fontWeight: 'bold', color: message.startsWith('Error') ? 'red' : 'green' }}>
                    {message}
                </p>
            )}

            <p style={{ marginTop: '20px' }}>
                Already have an account? <Link to="/login" style={{ color: '#007bff' }}>Login here</Link>
            </p>
        </div>
    );
};

export default Register;