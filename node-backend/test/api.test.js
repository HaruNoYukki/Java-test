import test from 'node:test';
import assert from 'node:assert';
import app from '../app.js'; 

test('Integration Test - Path Verification', async (t) => {
    const server = app.listen(0);
    const port = server.address().port;
    const baseUrl = `http://localhost:${port}`;

    t.after(() => server.close());

    await t.test('POST /api/tasks - Validation Check', async () => {
        const response = await fetch(`${baseUrl}/api/tasks`, { 
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ 
                status: 'pending',
                userId: 1 
                // Title is missing intentionally
            })
        });

        const body = await response.json();
        

        if (response.status !== 400) {
            console.log(`DEBUG: Server returned ${response.status} instead of 400`);
            console.log('Body:', body);
        }

        assert.strictEqual(response.status, 400, 'Middleware should intercept missing title');
        assert.ok(body.error, 'Should return an error message');
    });

    await t.test('GET /health - Should return operational status', async () => {

        const response = await fetch(`${baseUrl}/health`);
        const body = await response.json();

        assert.strictEqual(response.status, 200, 'Health endpoint should return 200 OK');


        assert.strictEqual(body.status, 'ok', 'Status should be "ok" for the Frontend');
        

        assert.strictEqual(body.node_service, 'UP', 'Node gateway must be UP');
        

        assert.ok(body.java_service, 'Response must include java_service status');
    });

    await t.test('GET /api/non-existent-route - Should return 404', async () => {
        const response = await fetch(`${baseUrl}/api/non-existent-route`);
        const body = await response.json();

        assert.strictEqual(response.status, 404, 'Unknown routes should return 404');
        assert.ok(body.message || body.error, 'Response should contain an error message');
    });

    await t.test('POST /api/tasks - Should return 400 for malformed JSON', async () => {
        const response = await fetch(`${baseUrl}/api/tasks`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: '{ "title": "Missing closing brace"' // Intentional syntax error
        });
    assert.strictEqual(response.status, 400);
    });

    await t.test('POST /api/tasks - Should handle extremely large titles (Boundary Test)', async () => {
        const largeTitle = 'A'.repeat(10000); // 10k characters
        const response = await fetch(`${baseUrl}/api/tasks`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ 
                title: largeTitle,
                status: 'pending',
                userId: 1
            })
        });
        assert.ok(response.status === 201 || response.status === 200 || response.status === 413);
    });
});