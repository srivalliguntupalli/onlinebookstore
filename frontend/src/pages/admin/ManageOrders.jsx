import { useEffect, useState } from 'react';
import { getAdminOrders, updateOrderStatus } from '../../api/adminApi';
import AdminNav from '../../components/admin/AdminNav.jsx';
import { orderStatuses } from '../../utils/constants.js';
import { currency, shortDate } from '../../utils/formatters.js';

const statusClass = (status) => `status-pill status-${String(status || '').toLowerCase()}`;

export default function ManageOrders() {
  const [orders, setOrders] = useState([]);
  const [trackingDrafts, setTrackingDrafts] = useState({});
  const load = () => getAdminOrders({ size: 50, sort: 'placedAt,desc' }).then((response) => {
    const nextOrders = response.data.content || [];
    setOrders(nextOrders);
    setTrackingDrafts(Object.fromEntries(nextOrders.map((order) => [order.orderId, order.trackingNumber || ''])));
  });
  useEffect(() => { load(); }, []);

  const saveOrder = (order, nextStatus = order.orderStatus) => {
    updateOrderStatus(order.orderId, {
      orderStatus: nextStatus,
      trackingNumber: trackingDrafts[order.orderId] || null
    }).then(load);
  };

  return (
    <section className="container page-section">
      <AdminNav />
      <div className="section-heading">
        <div>
          <p className="section-kicker">Fulfillment desk</p>
          <h1>Manage Orders</h1>
        </div>
      </div>
      <div className="admin-order-list">
        {orders.map((order) => (
          <div className="admin-order-card" key={order.orderId}>
            <div>
              <span className={statusClass(order.orderStatus)}>{order.orderStatus}</span>
              <h2>{order.orderNumber}</h2>
              <p>{order.shippingFullName} | {order.shippingPhoneNumber}</p>
              <p>{shortDate(order.placedAt)} | {(order.items || []).reduce((total, item) => total + Number(item.quantity || 0), 0)} books</p>
            </div>
            <strong>{currency(order.grandTotal)}</strong>
            <label>Status
              <select className="form-select" value={order.orderStatus} onChange={(e) => saveOrder(order, e.target.value)}>
                {orderStatuses.map((status) => <option key={status}>{status}</option>)}
              </select>
            </label>
            <label>Tracking Number
              <input
                className="form-control"
                placeholder="Enter courier tracking ID"
                value={trackingDrafts[order.orderId] || ''}
                onChange={(e) => setTrackingDrafts({ ...trackingDrafts, [order.orderId]: e.target.value })}
              />
            </label>
            <button className="btn btn-primary" onClick={() => saveOrder(order)}>Save Tracking</button>
          </div>
        ))}
      </div>
    </section>
  );
}
