import React from 'react';
import { Link } from 'react-router-dom';

const Welcome = () => {
    return (
        <div style={{ textAlign: 'center', marginTop: '100px', fontFamily: 'Arial' }}>
            <h1 style={{ fontSize: '3rem', color: '#333' }}>Welcome to JobDhundo.com</h1>
            <p style={{ fontSize: '1.2rem', color: '#666', marginBottom: '40px' }}>
                Your next big career move starts here.
            </p>

            <div style={{ display: 'flex', justifyContent: 'center', gap: '20px' }}>
                <Link to="/login" style={buttonStyle('#007bff')}>
                    Login
                </Link>
                <Link to="/register" style={buttonStyle('#28a745')}>
                    Register
                </Link>
            </div>
        </div>
    );
};

// A quick helper function to make our buttons look nice
const buttonStyle = (bgColor) => ({
    padding: '12px 24px',
    backgroundColor: bgColor,
    color: 'white',
    textDecoration: 'none',
    borderRadius: '5px',
    fontSize: '1.1rem',
    fontWeight: 'bold'
});

export default Welcome;