# Pencil Go – School Supply Store frontend

React + Vite frontend for the School Supply Store microservices backend.
Every request goes to the **API gateway (http://localhost:8080)** through the Vite proxy (`/api` → gateway), so no CORS setup is needed.

## Run

1. Start the backend (in the repository root, one folder up): `docker compose up -d --build`
2. Open this `frontend` folder and install packages (first time only): `npm install`
3. Add the 12 shop products to product-service (first time only): `npm run seed`
4. Start the frontend: `npm run dev`
5. Open http://localhost:5173/school_supply_store/

## Pages and the backend calls they make

| Page | Backend call (through the gateway) |
|---|---|
| Log in / Register | `POST /api/v1/auth/register`, `POST /api/v1/auth/login` (returns userId and role) |
| Shop | `GET /api/v1/products/all-products` |
| My Cart → Place your order | `POST /api/v1/orders/place-order` (stock is checked and reduced) |
| Your order → status and total | `GET /api/v1/orders/{id}` |
| Your order → Pay now | `POST /api/v1/payments/pay` (CARD or CASH) |
| Your order → Cancel | `POST /api/v1/orders/cancel/{id}` (stock is returned) |

After login, every request carries the `X-User-Id` and `X-User-Role` headers (see `src/api.js`).
The cart is kept in the browser (localStorage) until the order is placed.
