function StoreAnalytics({ analytics }) {
  if (!analytics) return null;

  return (
    <div className="store-analytics">
      <h2>Store Analytics</h2>
      <div className="analytics-grid">
        <div>
          <div>Items Purchased:</div>
          <div>{analytics.itemsQuantity}</div>
        </div>
        <div>
          <div>Total Amount:</div>
          <div>${analytics.totalAmount.toFixed(2)}</div>
        </div>
        <div>
          <div>Discount Codes:</div>
          <div>{analytics.coupons.length > 0 ? analytics.coupons.join(', ') : 'None'}</div>
        </div>
        <div>
          <div>Total Discount:</div>
          <div>${analytics.discountAmount.toFixed(2)}</div>
        </div>
      </div>
    </div>
  );
}

export default StoreAnalytics;

