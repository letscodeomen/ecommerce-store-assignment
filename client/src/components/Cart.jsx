import { useState } from 'react';
import CartItem from './CartItem';

function Cart({ cart, coupon, onClearCart, onCheckout }) {
  const [useCoupon, setUseCoupon] = useState(false);

  const total = cart && cart.items ? 
    cart.items.reduce((sum, item) => sum + (item.cost * item.quantity), 0) : 0;

  const handleCheckout = () => {
    const couponCode = useCoupon && coupon && coupon.couponCode ? coupon.couponCode : null;
    console.log('Checkout with coupon:', couponCode);
    onCheckout(couponCode);
  };

  return (
    <div className="cart-section">
      <h2>Shopping Cart</h2>
      <button onClick={onClearCart}>Clear Cart</button>

      <div className="cart-items">
        {cart && cart.items && cart.items.length > 0 ? (
          <>
            <p>Items: {cart.itemsCount}</p>
            {cart.items.map((item) => (
              <CartItem key={item.itemId} item={item} />
            ))}
          </>
        ) : (
          <p>Cart is empty</p>
        )}
      </div>

      {coupon && coupon.couponCode && (
        <div className="coupon-section">
          <input type="text" value={coupon.couponCode} readOnly />
          <label>
            <input 
              type="checkbox" 
              checked={useCoupon}
              onChange={(e) => setUseCoupon(e.target.checked)}
            />
            Apply coupon (10% off)
          </label>
        </div>
      )}

      {cart && cart.items && cart.items.length > 0 && (
        <div className="cart-total">
          <span>Total: ${total.toFixed(2)}</span>
        </div>
      )}

      <button onClick={handleCheckout}>Checkout</button>
    </div>
  );
}

export default Cart;

