import ItemCard from './ItemCard';

function ItemList({ items, onAddToCart }) {
  if (!items || items.length === 0) {
    return <div>No items</div>;
  }

  return (
    <div className="item-list">
      <h2>All Items in Store</h2>
      <div className="items-grid">
        {items.map((item) => (
          <ItemCard key={item.itemId} item={item} onAddToCart={onAddToCart} />
        ))}
      </div>
    </div>
  );
}

export default ItemList;

