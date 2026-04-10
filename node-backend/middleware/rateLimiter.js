// Almacena las IPs y cuántas peticiones han hecho
const requestCounts = new Map();

const rateLimiter = (limit, windowMs) => {
    return (req, res, next) => {
        const ip = req.ip || req.connection.remoteAddress;
        const currentTime = Date.now();

        if (!requestCounts.has(ip)) {
            requestCounts.set(ip, { count: 1, startTime: currentTime });
            return next();
        }

        const userData = requestCounts.get(ip);

        // Si ya pasó el tiempo de la ventana, reiniciamos su contador
        if (currentTime - userData.startTime > windowMs) {
            userData.count = 1;
            userData.startTime = currentTime;
            return next();
        }

        // Si está dentro de la ventana de tiempo, sumamos 1
        userData.count++;

        if (userData.count > limit) {
            return res.status(429).json({
                error: 'Too Many Requests',
                message: `Has excedido el límite de ${limit} peticiones. Intenta más tarde.`
            });
        }

        next();
    };
};

module.exports = { rateLimiter };