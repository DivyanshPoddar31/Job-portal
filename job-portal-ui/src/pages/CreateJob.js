import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import api from '../services/api';

const CreateJob = () => {
    const [title, setTitle] = useState('');
    const [description, setDescription] = useState('');
    const [location, setLocation] = useState('');
    const [salary, setSalary] = useState('');
    const [message, setMessage] = useState('');

    const navigate = useNavigate();

    const handlePostJob = async (e) => {
        e.preventDefault();
        try {
            // Send the new job to Spring Boot
            await api.post('/jobs', {
                title,
                description,
                location,
                salary: parseFloat(salary) // Ensure salary is a number!
            });

            setMessage('Success! Job posted to JobDhundo.');

            // Redirect back to the dashboard after 1.5 seconds to see the new job
            setTimeout(() => {
                navigate('/dashboard');
            }, 1500);

        } catch (error) {
            setMessage('Error: ' + (error.response?.data?.message || 'Failed to post job. Are you logged in as an Employer?'));
        }
    };

    return (
        <div style={{ padding: '40px', maxWidth: '600px', margin: '0 auto', fontFamily: 'Arial' }}>
            <h2>Post a New Job</h2>
            <form onSubmit={handlePostJob} style={{ display: 'flex', flexDirection: 'column', gap: '15px' }}>
                <input
                    type="text"
                    placeholder="Job Title (e.g., Lead React Developer)"
                    value={title}
                    onChange={(e) => setTitle(e.target.value)}
                    required
                    style={inputStyle}
                />
                <textarea
                    placeholder="Job Description"
                    value={description}
                    onChange={(e) => setDescription(e.target.value)}
                    required
                    rows="5"
                    style={inputStyle}
                />
                <input
                    type="text"
                    placeholder="Location (e.g., Remote, Mumbai)"
                    value={location}
                    onChange={(e) => setLocation(e.target.value)}
                    required
                    style={inputStyle}
                />
                <input
                    type="number"
                    placeholder="Annual Salary ($)"
                    value={salary}
                    onChange={(e) => setSalary(e.target.value)}
                    required
                    style={inputStyle}
                />
                <button type="submit" style={{ padding: '12px', backgroundColor: '#28a745', color: 'white', border: 'none', borderRadius: '5px', cursor: 'pointer', fontSize: '1.1rem' }}>
                    Post Job
                </button>
            </form>

            {message && <p style={{ marginTop: '20px', fontWeight: 'bold', color: message.startsWith('Error') ? 'red' : 'green' }}>{message}</p>}
        </div>
    );
};

const inputStyle = {
    padding: '10px',
    borderRadius: '5px',
    border: '1px solid #ccc',
    fontSize: '1rem'
};

export default CreateJob;