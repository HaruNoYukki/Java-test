const cache = new Map();

const cacheMiddleware = (durationInSeconds) => {
    return (req, res, next) => {
        if (req.method !== 'GET') {
            return next();
        }

        const key = req.originalUrl;
        const cachedItem = cache.get(key);

        if (cachedItem && cachedItem.expiry > Date.now()) {
            return res.status(200).json(cachedItem.data);
        }

        const originalJson = res.json;
        res.json = function (body) {
            cache.set(key, {
                data: body,
                expiry: Date.now() + (durationInSeconds * 1000)
            });
            
            if (req.method !== 'GET') cache.clear();

            originalJson.call(this, body);
        };

        next();
    };
};

module.exports = { cacheMiddleware };