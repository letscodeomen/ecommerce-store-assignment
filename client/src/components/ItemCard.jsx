function ItemCard({ item, onAddToCart }) {
  return (
    <div className="item-card">
      <div>Item #{item.itemId}</div>
      <h3>{item.name}</h3>
      <p>{item.description}</p>
      <p className="item-price">${item.cost.toFixed(2)}</p>
      <button onClick={() => onAddToCart(item.itemId)}>Add to Cart</button>
    </div>
  );
}

export default ItemCard;

