import { useState } from "react";
import { productImage, hideBrokenImage } from "../images";

export function Shop({filteredProducts, loading, error}){
    let [addedId, setAddedId] = useState(null);

    function addToCartHandeler(product , quantityInp){
        let myCart = JSON.parse(localStorage.getItem("myCart")) || [];
        let qty = Number(quantityInp);
        let inCart = myCart.find((item) => item.id === product.id);
        if(inCart){
            inCart.qty = Math.min(inCart.qty + qty, product.quantity);
        }else{
            myCart.push({
                id: product.id,
                name: product.name,
                image: product.image,
                price: product.price,
                qty: qty,
            });
        }
        localStorage.setItem("myCart", JSON.stringify(myCart));
        setAddedId(product.id);
        setTimeout(() => setAddedId(null), 1200);
    }

    if(loading){
        return <section className="no-items"><h2>Loading products...</h2></section>;
    }
    if(error){
        return <section className="no-items"><h2 className="text-danger">{error}</h2></section>;
    }
    if(filteredProducts.length === 0){
        return <section className="no-items"><h2>No products found</h2></section>;
    }

    return(
        <section className="shop-page">
            <div className="all-products-container">
                <div className="row row-cols-xxl-5 row-cols-xl-4 row-cols-lg-3 row-cols-md-2 row-cols-sm-2 row-cols-1 row-gap-3">
                    {
                        filteredProducts.map((product)=>{
                            let quantity = "1";
                            let maxQty = Math.min(10, product.quantity);
                            return(
                                <div className="col" key={product.id}>
                                    <div className="product-container">
                                        <div className="product-img">
                                            <img src={productImage(product.image)} alt="" onError={hideBrokenImage} />
                                        </div>
                                        <div className="product-name">{product.name}</div>
                                        <div className="product-price">
                                        Price: ${product.price.toFixed(2)}
                                        </div>
                                        <div className={product.quantity > 0 ? "text-secondary" : "text-danger"}>
                                            {product.quantity > 0 ? `In stock: ${product.quantity}` : "Out of stock"}
                                        </div>
                                        <div className="select-container">
                                            <label htmlFor={"quantity-" + product.id}>Choose the quantity:</label>
                                            <select
                                                className="form-select"
                                                name="quantity"
                                                id={"quantity-" + product.id}
                                                disabled={maxQty === 0}
                                                onChange={(e)=>{
                                                    quantity = e.target.value;
                                                }}
                                                >
                                                {Array.from({ length: maxQty }, (_, i) => (
                                                    <option key={i + 1} value={i + 1}>{i + 1}</option>
                                                ))}
                                            </select>
                                        </div>
                                        <button type="button" className="btn btn-success"
                                            disabled={maxQty === 0}
                                            onClick={() =>addToCartHandeler(product , quantity)}
                                        >{addedId === product.id ? "Added ✓" : "add to cart"}</button>
                                    </div>
                                </div>
                            )
                        })
                    }
                </div>
            </div>
        </section>
    );
}
