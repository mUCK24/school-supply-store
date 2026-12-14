import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { getSession, placeOrder } from "../api";
import { productImage, hideBrokenImage } from "../images";

export function MyCart({onOrderPlaced}){
    let navigate = useNavigate();
    let [myCart , setMyCart] = useState(JSON.parse(localStorage.getItem("myCart")) || []);
    let [error, setError] = useState('');
    let [busy, setBusy] = useState(false);

    let totalPrice = 0;
    let numberOfItems = 0;
    myCart.forEach(product => {
        totalPrice += product.qty * product.price;
        numberOfItems += product.qty;
    });

    function saveCart(cart){
        localStorage.setItem('myCart', JSON.stringify(cart));
        setMyCart(cart);
    }

    function removeFromCartHandler(product){
        saveCart(myCart.filter((item) => item.id !== product.id));
    }

    async function placeYourOrderBtn(){
        let session = getSession();
        if(!session){
            navigate('/Login');
            return;
        }
        setError('');
        setBusy(true);
        try{
            // POST /api/v1/orders/place-order -> order-service checks stock and reduces it in product-service
            let order = await placeOrder(
                session.userId,
                myCart.map((item) => ({ productId: item.id, quantity: item.qty }))
            );
            let key = 'orders_' + session.userId;
            let myOrders = JSON.parse(localStorage.getItem(key)) || [];
            myOrders.unshift({ id: order.id, items: myCart });
            localStorage.setItem(key, JSON.stringify(myOrders));
            saveCart([]);
            onOrderPlaced();
            navigate('/YourOrder');
        }catch(e){
            setError(e.message);
        }finally{
            setBusy(false);
        }
    }

    if(myCart.length === 0){
        return(
            <section className="no-items">
                <h2>
                    No Items in the cart yet
                </h2>
            </section>
        )
    }
    return(
        <section className="mycart-page">
            <div className="container row row-cols-xl-2 row-cols-lg-1">
                <div className="all-products-in-my-cart-container">
                        {
                            myCart.map((product)=>{
                                return(
                                    <div className="product-in-my-cart-container" key={product.id}>
                                        <div className="product-img-container">
                                            <img src={productImage(product.image)} alt="" onError={hideBrokenImage} />
                                        </div>
                                        <div className="description-container">
                                            <div className="product-name">{product.name}</div>
                                            <div className="product-price">
                                                Price: ${product.price.toFixed(2)}
                                            </div>
                                            <div className="select-container">
                                                <p>Quantity: {product.qty}</p>
                                            </div>
                                            <button type="button" className="btn btn-danger btn-lg"
                                                onClick={() => removeFromCartHandler(product)}
                                            >Remove from cart</button>
                                        </div>
                                    </div>
                                )
                            })
                        }
                </div>
                <div className="payment-summary">
                    <div className="text-container">
                        <h2 >
                            Payment Summary
                        </h2>
                        <h4>
                            Item(s): {numberOfItems}
                        </h4>
                        <h4>
                            <span className="text-success">Total Price: $ {totalPrice.toFixed(2)}</span>
                        </h4>
                        {!getSession() && <p className="text-secondary">You need to <Link to="/Login">log in</Link> to order.</p>}
                        {error && <div className="alert alert-danger py-2">{error}</div>}
                    </div>
                    <button
                        type="button" className="btn btn-success"
                        disabled={busy}
                        onClick={placeYourOrderBtn}
                    >{busy ? "Placing order..." : "Place your order"}</button>
                </div>
            </div>
        </section>
    )
}
