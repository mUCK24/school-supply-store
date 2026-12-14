import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { getSession, getOrder, cancelOrder, pay } from "../api";
import { productImage, hideBrokenImage } from "../images";

const badge = { PENDING: "bg-warning text-dark", PAID: "bg-success", CANCELLED: "bg-secondary" };

export function YourOrder({onStockChanged}){
    let session = getSession();
    let key = session ? 'orders_' + session.userId : null;
    let [orders, setOrders] = useState(key ? JSON.parse(localStorage.getItem(key)) || [] : []);
    let [details, setDetails] = useState({});   // order id -> order from order-service
    let [methods, setMethods] = useState({});   // order id -> CARD / CASH
    let [messages, setMessages] = useState({}); // order id -> {type, text}
    let [busyId, setBusyId] = useState(null);

    function refresh(id){
        // GET /api/v1/orders/{id} -> status and total from order-service
        return getOrder(id)
            .then((order) => setDetails((d) => ({ ...d, [id]: order })))
            .catch(() => setDetails((d) => ({ ...d, [id]: { missing: true } })));
    }

    useEffect(() => {
        orders.forEach((o) => refresh(o.id));
    // eslint-disable-next-line react-hooks/exhaustive-deps
    }, []);

    async function run(id, action, okText){
        setBusyId(id);
        setMessages((m) => ({ ...m, [id]: null }));
        try{
            await action();
            setMessages((m) => ({ ...m, [id]: { type: "success", text: okText } }));
            await refresh(id);
        }catch(e){
            setMessages((m) => ({ ...m, [id]: { type: "danger", text: e.message } }));
        }finally{
            setBusyId(null);
        }
    }

    function payOrder(id){
        let method = methods[id] || "CARD";
        // POST /api/v1/payments/pay -> payment-service checks the order and marks it PAID in order-service
        run(id, () => pay(id, method), "Paid by " + method.toLowerCase());
    }

    function cancel(id){
        // POST /api/v1/orders/cancel/{id} -> order-service returns the stock to product-service
        run(id, async () => { await cancelOrder(id); onStockChanged(); }, "Order cancelled");
    }

    function removeFromList(id){
        let temp = orders.filter((o) => o.id !== id);
        localStorage.setItem(key, JSON.stringify(temp));
        setOrders(temp);
    }

    if(!session){
        return(
            <section className="no-items">
                <h2><Link to="/Login">Log in</Link> to see your orders</h2>
            </section>
        );
    }
    if(orders.length === 0){
        return(
            <section className="no-items">
                <h2>
                    No Items have been ordered yet
                </h2>
            </section>
        );
    }
    return(
        <section className="your-order-page">
            <div className="all-products-in-my-cart-container">
                {
                    orders.map((oneOrder)=>{
                        let order = details[oneOrder.id];
                        let status = order && order.status;
                        let msg = messages[oneOrder.id];
                        let busy = busyId === oneOrder.id;
                        return(
                            <div className="order rounded my-3 p-3" key={oneOrder.id}>
                                <div className="d-flex gap-3 align-items-center flex-wrap justify-content-center">
                                    <span className="text-secondary small">Order {oneOrder.id.slice(0, 8)}</span>
                                    {status && <span className={"badge fs-6 " + (badge[status] || "bg-info")}>{status}</span>}
                                    {order && !order.missing && <strong>Total: ${order.totalAmount.toFixed(2)}</strong>}
                                    {order && order.missing && <span className="text-danger">Order not found</span>}
                                </div>
                                {
                                    oneOrder.items.map((product)=>{
                                        return(
                                            <div className="product-in-my-cart-container row row-cols-sm-2 row-cols-1 row-gap-3 justify-content-center my-2" key={product.id}>
                                                <div className="product-img-container col">
                                                    <img src={productImage(product.image)} alt="" onError={hideBrokenImage} />
                                                </div>
                                                <div className="description-container col">
                                                    <div className="product-name">{product.name}</div>
                                                    <div className="product-price">
                                                        Price: ${product.price.toFixed(2)}
                                                    </div>
                                                    <div className="select-container">
                                                        <p>Quantity: {product.qty}</p>
                                                    </div>
                                                </div>
                                            </div>
                                        );
                                    })
                                }
                                {msg && <div className={"alert py-2 alert-" + msg.type}>{msg.text}</div>}
                                {status === "PENDING" && (
                                    <div className="d-flex gap-2 align-items-center flex-wrap justify-content-center my-2">
                                        <select className="form-select w-auto" value={methods[oneOrder.id] || "CARD"}
                                            onChange={(e) => setMethods((m) => ({ ...m, [oneOrder.id]: e.target.value }))}>
                                            <option value="CARD">Card</option>
                                            <option value="CASH">Cash</option>
                                        </select>
                                        <button type="button" className="btn btn-success btn-lg" disabled={busy}
                                            onClick={() => payOrder(oneOrder.id)}>Pay now</button>
                                        <button type="button" className="btn btn-danger btn-lg" disabled={busy}
                                            onClick={() => cancel(oneOrder.id)}>Cancel your order</button>
                                    </div>
                                )}
                                {(status === "CANCELLED" || (order && order.missing)) && (
                                    <button type="button" className="btn btn-outline-secondary my-2"
                                        onClick={() => removeFromList(oneOrder.id)}>Remove from list</button>
                                )}
                            </div>
                        );
                    })
                }
            </div>
        </section>
    );
}
