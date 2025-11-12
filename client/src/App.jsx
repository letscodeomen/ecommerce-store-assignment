import { useState, useEffect } from 'react';
import './App.css';
import StoreAnalytics from './components/StoreAnalytics';
import ItemList from './components/ItemList';
import Cart from './components/Cart';

const API_BASE_URL = 'http://localhost:3020';

function App() {
  const [userId, setUserId] = useState('1234');
  const [items, setItems] = useState([]);
  const [cart, setCart] = useState(null);
  const [coupon, setCoupon] = useState(null);
  const [analytics, setAnalytics] = useState(null);
  const [message, setMessage] = useState('');

  const showMessage = (text) => {
    setMessage(text);
    setTimeout(() => setMessage(''), 2000);
  };

  const fetchItems = async () => {
    const response = await fetch(`${API_BASE_URL}/items/fetch?offset=0&limit=20`);
    const data = await response.json();
    console.log('Fetched items:', data.items.length);
    setItems(data.items);
  };

  const fetchCart = async (userIdParam) => {
    if (!userIdParam) return;
    const response = await fetch(`${API_BASE_URL}/user/cart/${userIdParam}`);
    const data = await response.json();
    console.log('Cart data:', data);
    setCart(data);
  };

  const addToCart = async (itemId) => {
    console.log('Adding item to cart:', itemId);
    const response = await fetch(`${API_BASE_URL}/user/cart/add`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ userId, itemId }),
    });
    const data = await response.json();
    console.log('Item added:', data);
    showMessage('Item added to cart');
    fetchCart(userId);
  };

  const clearCart = async () => {
    console.log('Clearing cart');
    await fetch(`${API_BASE_URL}/user/cart/${userId}`, { method: 'DELETE' });
    showMessage('Cart cleared');
    fetchCart(userId);
  };

  const fetchCoupon = async () => {
    const response = await fetch(`${API_BASE_URL}/user/coupon`);
    const data = await response.json();
    console.log('Coupon:', data);
    setCoupon(data);
  };

  const checkout = async (couponCode) => {
    console.log('Checkout with coupon:', couponCode);
    const response = await fetch(`${API_BASE_URL}/user/order/checkout/${userId}`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ userId, coupon: couponCode || null }),
    });
    const data = await response.json();
    console.log('Checkout result:', data);
    showMessage('Order placed: ' + data.orderId);
    fetchCart(userId);
    fetchCoupon();
    fetchAnalytics();
  };

  const fetchAnalytics = async () => {
    const response = await fetch(`${API_BASE_URL}/admin/analytics`);
    const data = await response.json();
    console.log('Analytics:', data);
    setAnalytics(data);
  };

  useEffect(() => {
    console.log('App started');
    fetchItems();
    fetchAnalytics();
    fetchCoupon();
    fetchCart(userId);
  }, []);

  return (
    <div className="app">
      <StoreAnalytics analytics={analytics} />

      <div className="user-section">
        <label>User ID: </label>
        <input 
          type="text" 
          value={userId} 
          onChange={(e) => setUserId(e.target.value)}
          maxLength="4"
        />
      </div>

      {message && <div className="message">{message}</div>}

      <div className="main-content">
        <div className="items-section">
          <ItemList items={items} onAddToCart={addToCart} />
        </div>

        <div className="cart-wrapper">
          <Cart
            cart={cart}
            coupon={coupon}
            onClearCart={clearCart}
            onCheckout={checkout}
          />
        </div>
      </div>
    </div>
  );
}

export default App;
