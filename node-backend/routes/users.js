const express = require('express');
const router = express.Router();
const userController = require('../controllers/userController');
const validateUser = require('../middleware/userValidation');
const { cacheMiddleware } = require('../middleware/cache');

router.get('/', cacheMiddleware(60), userController.getAllUsers);
router.get('/:id', userController.getUserById);
router.post('/', validateUser, userController.createUser);

module.exports = router;
