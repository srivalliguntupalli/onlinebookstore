import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { PackageCheck, Truck } from 'lucide-react';
import { getOrders } from '../../api/orderApi';
import EmptyState from '../../components/common/EmptyState.jsx';
import Loading from '../../components/common/Loading.jsx';
import { currency, shortDate } from '../../utils/formatters.js';

const statusClass = (status) => `status-pill status-${String(status || '').toLowerCase()}`;

export default function OrderHistory() {
  const [orders, setOrders] = useState(null);

  useEffect(() => {
    getOrders().then((response) => setOrders(response.data.content || []));
  }, []);

  if (!orders) return <Loading />;

  return (
    <section className="container page-section user-orders-page">
      <div className="section-heading">
        <div>
          <p className="section-kicker">Your purchases</p>
          <h1>Order History</h1>
        </div>
      </div>
      {!orders.length && <EmptyState title="No orders yet" />}
      <div className="user-order-list">
        {orders.map((order) => (
          <Link className="user-order-card" key={order.orderId} to={`/orders/${order.orderNumber}`}>
            <div className="user-order-main">
              <span className={statusClass(order.orderStatus)}>{order.orderStatus}</span>
              <h2>{order.orderNumber}</h2>
              <p>{shortDate(order.placedAt)} | {(order.items || []).reduce((total, item) => total + Number(item.quantity || 0), 0)} books</p>
            </div>
            <div className="user-order-track">
              {order.trackingNumber ? <Truck size={18} /> : <PackageCheck size={18} />}
              <span>{order.trackingNumber || 'Tracking not assigned yet'}</span>
            </div>
            <strong>{currency(order.grandTotal)}</strong>
          </Link>
        ))}
      </div>
    </section>
  );
}
