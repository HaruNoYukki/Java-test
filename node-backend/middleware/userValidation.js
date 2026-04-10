const validateUser = (req, res, next) => {
    const { name, email, role } = req.body;
    const errors = [];
    
    if (!name || typeof name !== 'string' || name.trim().length < 3) {
        errors.push('Name is required and must be a non-empty string and at least 3 characters long.');
    }

    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!email || typeof email !== 'string' || !emailRegex.test(email)) {
        errors.push('A valid email is required.');
    }

    const validRoles = ['developer', 'designer', 'manager'];
    if (!role || !validRoles.includes(role)) {
        errors.push('A valid role is required.');
    }

    if (errors.length > 0) {
        return res.status(400).json({ message: 'Validation failed', errors: errors });
    }

    next();
};

module.exports = validateUser;