// Adds the shop's 12 products (src/data/products.js) to product-service through the gateway.
// Run once after "docker compose up":   npm run seed
// Products whose name already exists are skipped, so it is safe to run again.
import products from '../src/data/products.js';

const GATEWAY = process.env.GATEWAY || 'http://localhost:8080';
const STOCK = 50;

const existing = await fetch(`${GATEWAY}/api/v1/products/all-products`).then((r) => r.json());
const names = new Set(existing.map((p) => p.name));

for (const p of products) {
    if (names.has(p.name)) {
        console.log(`skip   ${p.name} (already exists)`);
        continue;
    }
    const res = await fetch(`${GATEWAY}/api/v1/products/add-product`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json', 'X-User-Role': 'ADMIN' },
        body: JSON.stringify({
            name: p.name,
            image: p.image,
            price: p.priceInCents / 100,
            keywords: p.keywords,
            quantity: STOCK,
        }),
    });
    const body = await res.json();
    console.log(body.id ? `added  ${p.name}` : `FAILED ${p.name}: ${JSON.stringify(body)}`);
}
