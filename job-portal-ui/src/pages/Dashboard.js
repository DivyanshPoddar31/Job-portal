import React, { useState, useEffect } from 'react';
import api from '../services/api';
import { useNavigate } from 'react-router-dom';

const Dashboard = () => {
    const [jobs, setJobs] = useState([]);
    const [error, setError] = useState('');
    const navigate = useNavigate();

    // This runs automatically when the page loads
    useEffect(() => {
        const fetchJobs = async () => {
            try {
                // Notice we don't need to pass the token here!
                // Our api.js interceptor automatically attaches it.
                const response = await api.get('/jobs');
                setJobs(response.data);
            } catch (err) {
                setError('Failed to load jobs. Please log in again.');
                if (err.response?.status === 401 || err.response?.status === 403) {
                    navigate('/login'); // Kick them out if token is missing/expired
                }
            }
        };

        fetchJobs();
    }, [navigate]);

    return (
        <div style={{ padding: '40px', maxWidth: '800px', margin: '0 auto' }}>
            <h2>Job Board</h2>
            {error && <p style={{ color: 'red' }}>{error}</p>}

            <div style={{ display: 'flex', flexDirection: 'column', gap: '20px' }}>
                {jobs.length === 0 ? (
                    <p>No jobs available right now.</p>
                ) : (
                    jobs.map((job) => (
                        <div key={job.id} style={{ border: '1px solid #ccc', padding: '20px', borderRadius: '8px' }}>
                            <h3>{job.title}</h3>
                            <p><strong>Location:</strong> {job.location}</p>
                            <p><strong>Salary:</strong> ${job.salary}</p>
                            <p>{job.description}</p>
                            <button style={{ padding: '10px 15px', backgroundColor: '#28a745', color: 'white', border: 'none', cursor: 'pointer' }}>
                                Apply Now
                            </button>
                        </div>
                    ))
                )}
            </div>
        </div>
    );
};

export default Dashboard;