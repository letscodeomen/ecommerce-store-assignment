function CartItem({ item }) {
  return (
    <div className="cart-item-card">
      <span>{item.name}</span>
      <span>Qty: {item.quantity}</span>
      <span>${item.cost.toFixed(2)}</span>
    </div>
  );
}

export default CartItem;

