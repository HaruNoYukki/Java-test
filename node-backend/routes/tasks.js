const express = require('express');
const router = express.Router();
const taskController = require('../controllers/taskController');
const validateTask = require('../middleware/taskValidation');
const {validateTaskUpdate}  = require('../middleware/validateTaskUpdate');
const { cacheMiddleware } = require('../middleware/cache');

router.get('/', cacheMiddleware(60), taskController.getAllTasks);
router.post('/',  validateTask, taskController.createTask);
router.put('/:id', validateTaskUpdate, taskController.updateTask);

module.exports = router;
