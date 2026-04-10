const makeRequest = require('../utils/httpClient').makeRequest;

const validateTask = async (req, res, next) => {
    const { title, status, userId } = req.body;
    const errors = [];

    if (!title || title.trim().length < 3) {
        errors.push('Title is required and must be at least 3 characters long.');
    }

    const validStatuses = ['pending', 'in-progress', 'completed'];
    if (!status || !validStatuses.includes(status)) {
        errors.push('Status is required and must be: pending, in-progress or completed.');
    }

    if (!userId) {
       errors.push('User ID is required.');
    }else{
        try {
            await makeRequest(`/api/users/${userId}`, { method: 'GET' });
        } catch (error) {

            console.error('Error validating user ID:', error);

            if (error.statusCode === 404 || (error.message && error.message.includes('404'))|| error.message.toLowerCase().includes('not found')) {
                errors.push(`User with ID ${userId} does not exist.`);
            }else{
                errors.push('An error occurred while validating the user ID.');
            }
        }
    }
    if (errors.length > 0) {
        return res.status(400).json({ message: 'Validation failed', errors: errors });
    }

    next();
};

module.exports = (req, res, next) => {
    const { title } = req.body;
    if (!title || title.trim() === '') {
        return res.status(400).json({ error: 'Title is required' });
    }
    next();
};