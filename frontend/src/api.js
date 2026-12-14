// All calls go to the API gateway (http://localhost:8080) through the Vite proxy (/api -> gateway).
const BASE = '/api/v1';

export function getSession() {
    return JSON.parse(localStorage.getItem('session') || 'null');
}

export function setSession(session) {
    if (session) {
        localStorage.setItem('session', JSON.stringify(session));
    } else {
        localStorage.removeItem('session');
    }
    window.dispatchEvent(new Event('session-changed'));
}

async function request(path, { method = 'GET', body } = {}) {
    const session = getSession();
    const headers = { 'Content-Type': 'application/json' };
    if (session) {
        headers['X-User-Id'] = session.userId;
        headers['X-User-Role'] = session.role;
    }

    const res = await fetch(BASE + path, {
        method,
        headers,
        body: body ? JSON.stringify(body) : undefined,
    });

    const text = await res.text();
    let data = text;
    try {
        data = text ? JSON.parse(text) : null;
    } catch {
        // plain text answer (e.g. "Only customers can place orders")
    }

    if (!res.ok) {
        throw new Error((data && (data.message || data.error)) || text || res.statusText);
    }
    // user, product and payment services send errors as {status, message, errors} with HTTP 200
    if (data && typeof data.status === 'number' && data.status >= 400) {
        const details = data.errors ? ': ' + Object.values(data.errors).join(', ') : '';
        throw new Error(data.message + details);
    }
    return data;
}

// user-service
export const register = (user) => request('/auth/register', { method: 'POST', body: user });
export const login = (email, password) => request('/auth/login', { method: 'POST', body: { email, password } });

// product-service
export const getProducts = () => request('/products/all-products');

// order-service
export const placeOrder = (userId, products) =>
    request('/orders/place-order', { method: 'POST', body: { userId, products } });
export const getOrder = (id) => request('/orders/' + id);
export const cancelOrder = (id) => request('/orders/cancel/' + id, { method: 'POST' });

// payment-service
export const pay = (orderId, method) => request('/payments/pay', { method: 'POST', body: { orderId, method } });
