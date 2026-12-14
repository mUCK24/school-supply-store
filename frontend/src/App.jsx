import { useEffect, useState } from 'react'
import { HomePage } from './pages/HomePage'
import { Route , Routes} from 'react-router-dom'
import { NavBar } from './components/NavBar'
import { Shop } from './pages/Shop'
import { MyCart } from './pages/MyCart'
import { YourOrder } from './pages/YourOrder'
import { Login } from './pages/Login'
import { getProducts } from './api'
import './App.css'

function App() {
  let [text , setText] = useState('');
  let [products, setProducts] = useState([]);
  let [loading, setLoading] = useState(true);
  let [error, setError] = useState('');

  function loadProducts() {
    getProducts()
      // shop products (with a picture in public/images) first, test products from Postman after them
      .then((data) => { setProducts([...data].sort((a, b) => (b.image || '').startsWith('images/') - (a.image || '').startsWith('images/'))); setError(''); })
      .catch((e) => setError('Could not load products: ' + e.message))
      .finally(() => setLoading(false));
  }

  useEffect(loadProducts, []);

  let search = text.toLowerCase();
  let filteredProducts = products.filter((product) =>
    product.name.toLowerCase().includes(search) ||
    product.keywords.some((keyword) => keyword.toLowerCase().includes(search))
  )

  return (
    <>
      <NavBar setText={setText}/>
      <Routes>
        <Route element={<HomePage/>} path='/'></Route>
        <Route element={<Shop filteredProducts={filteredProducts} loading={loading} error={error}/>} path='/Shop'></Route>
        <Route element={<MyCart onOrderPlaced={loadProducts}/>} path='/MyCart'></Route>
        <Route element={<YourOrder onStockChanged={loadProducts}/>} path='/YourOrder'></Route>
        <Route element={<Login/>} path='/Login'></Route>
      </Routes>
    </>
  )
}

export default App
