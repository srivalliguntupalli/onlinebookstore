import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import { getOrder } from '../../api/orderApi';
import Loading from '../../components/common/Loading.jsx';
import { currency } from '../../utils/formatters.js';

export default function Invoice() {
  const { orderNumber } = useParams();
  const [order, setOrder] = useState(null);

  useEffect(() => {
    getOrder(orderNumber).then((response) => setOrder(response.data));
  }, [orderNumber]);

  if (!order) return <Loading />;

  return (
    <section className="container page-section invoice-page">
      <h1>Invoice</h1>
      <div className="invoice-box">
        <p><strong>Order:</strong> {order.orderNumber}</p>
        <p><strong>Customer:</strong> {order.shippingFullName}</p>
        <p><strong>Address:</strong> {order.shippingAddressLine1}, {order.shippingCity}, {order.shippingState}</p>
        <table className="table">
          <thead><tr><th>Book</th><th>Qty</th><th>Total</th></tr></thead>
          <tbody>
            {order.items.map((item) => <tr key={item.orderItemId}><td>{item.bookTitle}</td><td>{item.quantity}</td><td>{currency(item.lineTotal)}</td></tr>)}
          </tbody>
        </table>
        <h2>{currency(order.grandTotal)}</h2>
      </div>
    </section>
  );
}
