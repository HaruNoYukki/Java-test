# Java Candidate Checklist

Use this checklist to track your progress through the **Java developer** test.

## Phase 1: Setup (30 minutes)

- [ x ] Forked/cloned the repository or set up `java-test/`
- [ x ] Installed Java 11+
- [ x ] Installed Maven 3.6+
- [ x ] Installed Node.js 16+
- [ x ] Installed dependencies (`npm install` in `node-backend` and `react-frontend`)
- [ x ] Started Java backend on port 8080
- [ x ] Started Node.js backend on port 3000
- [ x ] Started React frontend on port 5173
- [ x ] Verified application works end-to-end
- [ x ] Tested existing endpoints manually

## Phase 2: Core Requirements (2–3 hours)

### User Creation Endpoint (`POST /api/users`)
- [ x ] Added endpoint in Java backend
- [ x ] Validates `name`, `email`, `role` fields
- [ x ] Validates email format
- [ x ] Generates unique ID
- [ x ] Returns 201 with created user
- [ x ] Returns 400 for invalid input
- [ x ] New users appear in `GET /api/users`

### Task Creation Endpoint (`POST /api/tasks`)
- [ x ] Added endpoint in Java backend
- [ x ] Validates `title`, `status`, `userId` fields
- [ x ] Validates status enum (`pending` / `in-progress` / `completed`)
- [ x ] Validates `userId` exists
- [ x ] Generates unique ID
- [ x ] Returns 201 with created task
- [ x ] Returns 400 for invalid input
- [ x ] New tasks appear in `GET /api/tasks`

### Task Update Endpoint (`PUT /api/tasks/{id}`)
- [ x ] Added endpoint in Java backend
- [ x ] Supports partial updates
- [ x ] Validates `status` if provided
- [ x ] Validates `userId` if provided
- [ x ] Returns 200 with updated task
- [ x ] Returns 404 if task not found
- [ x ] Returns 400 for invalid input

### Request Logging
- [ x ] Added logging for all Java backend requests
- [ x ] Logs HTTP method
- [ x ] Logs request path
- [ x ] Logs response status code
- [ x ] Logs response time/duration
- [ x ] Logs errors with context
- [ x ] Logs are readable and consistent

## Phase 3: Advanced Requirements (Optional)

- [ x ] Data persistence (e.g., database or JSON file)
- [ x ] Caching layer with expiration
- [ x ] Request validation middleware/filter
- [ x ] Enhanced health check
- [ x ] Other advanced features (Rate lmiter)

## Phase 4: Code Quality

### Testing
- [ x ] Unit tests for service/data store
- [ x ] Integration tests for HTTP endpoints
- [ x ] Test error cases
- [ x ] Test edge cases

### Code Organization
- [ x ] Follows Java and Spring naming conventions
- [ x ] Methods are focused and single-purpose
- [ x ] Meaningful comments for complex logic
- [ x ] No unused code

### Error Handling
- [ x ] Appropriate HTTP status codes
- [ x ] Meaningful error messages
- [ x ] Errors logged with context
- [ x ] Internal errors not exposed to clients

### Documentation
- [ x ] Javadoc on key classes/methods
- [ x ] API endpoint documentation
- [ x ] Updated README
- [ x ] Design decisions documented

## Phase 5: Bonus Tasks (Optional)

- [ ] Authentication/API keys
- [ x ] Rate limiting
- [ ] Metrics/observability
- [ - ] Database integration

## Submission

- [ - ] All required features implemented
- [ x ] Code compiles without errors
- [ x ] All services run successfully
- [ x ] Tests written and passing (if added)
- [ x ] Documentation updated
- [ x ] Code review notes (optional)

## Notes

Use this space to track any issues, questions, or design decisions:

```
I opted for a JSON-based DataStore to ensure the project remains portable and self-contained, prioritizing system reliability with ConcurrentHashMap for thread safety and Rate Limiting at the Gateway level
```
