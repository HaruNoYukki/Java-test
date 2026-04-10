const makeRequest = require('../utils/httpClient').makeRequest;

const validateTaskUpdate = async (req, res, next) => {

    const { title, status, userId } = req.body; 
    const errors = [];

    if (title !== undefined) {
        if (title.trim().length < 3) {
            errors.push('Title must be at least 3 characters long.');
        }
    }

    if (status !== undefined) {
        const validStatuses = ['pending', 'in-progress', 'completed'];
        if (!validStatuses.includes(status)) {
            errors.push('Status must be: pending, in-progress or completed.');
        }
    }

    if (userId !== undefined) {
        try {
            const javaResponse = await makeRequest(`/api/users/${userId}`, { method: 'GET' });
            if (javaResponse && javaResponse.error !== undefined) {
                errors.push(`User with ID ${userId} does not exist.`);
            }
        } catch (error) {
            const isNotFoundError = error.statusCode === 404 || (error.error !== undefined);
            if (isNotFoundError) {
                errors.push(`User with ID ${userId} does not exist.`);
            } else {
                errors.push('Could not verify user existence.');
            }
        }
    }
    
    if (errors.length > 0) {
        return res.status(400).json({ message: 'Validation failed', errors });
    }

    next();
};

module.exports = { validateTaskUpdate };