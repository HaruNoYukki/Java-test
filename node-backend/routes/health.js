const express = require('express');
const router = express.Router();
const makeRequest = require('../utils/httpClient').makeRequest;

router.get('/health', async (req, res) => {
    try {
        const javaHealth = await makeRequest('/api/health', { method: 'GET' });
        res.status(200).json({
            status: 'ok',
            node_service: 'UP',
            java_service: javaHealth.status,
            uptime_seconds: process.uptime(),
            dependencies: javaHealth
        });
    } catch (error) {
        console.error('Error checking health of Java service:', error.message);
        res.status(503).json({
            status: 'error',
            node_service: 'UP',
            java_service: 'DOWN',
            message: 'Central core is unreachable'
        });
    }
});

module.exports = router;
