import { useEffect, useState } from 'react';
import { AlertTriangle, BookOpen, CheckCircle2, Clock3, IndianRupee, Package, ShoppingBag, Users } from 'lucide-react';
import { getAdminOrders, getDashboard, getUsers } from '../../api/adminApi';
import AdminNav from '../../components/admin/AdminNav.jsx';
import Loading from '../../components/common/Loading.jsx';
import { orderStatuses } from '../../utils/constants.js';
import { currency, shortDate } from '../../utils/formatters.js';

const statusLabels = {
  PENDING: 'Pending',
  CONFIRMED: 'Confirmed',
  SHIPPED: 'Shipped',
  DELIVERED: 'Delivered',
  CANCELLED: 'Cancelled'
};

const statusClass = (status) => `status-pill status-${String(status || '').toLowerCase()}`;

export default function AdminDashboard() {
  const [stats, setStats] = useState(null);
  const [orders, setOrders] = useState([]);
  const [users, setUsers] = useState([]);

  useEffect(() => {
    Promise.all([
      getDashboard(),
      getAdminOrders({ size: 50, sort: 'placedAt,desc' }),
      getUsers({ size: 50, sort: 'userId,desc' })
    ]).then(([statsResponse, ordersResponse, usersResponse]) => {
      setStats(statsResponse.data);
      setOrders(ordersResponse.data.content || []);
      setUsers(usersResponse.data.content || []);
    });
  }, []);

  if (!stats) return <Loading />;

  const openOrders = orders.filter((order) => !['DELIVERED', 'CANCELLED'].includes(order.orderStatus)).length;
  const deliveredOrders = orders.filter((order) => order.orderStatus === 'DELIVERED').length;
  const pendingOrders = orders.filter((order) => order.orderStatus === 'PENDING').length;
  const activeCustomers = users.filter((user) => !user.roles?.includes('ROLE_ADMIN') && user.enabled).length;
  const totalItemsSold = orders
    .filter((order) => order.orderStatus !== 'CANCELLED')
    .flatMap((order) => order.items || [])
    .reduce((total, item) => total + Number(item.quantity || 0), 0);
  const statusCounts = orderStatuses.map((status) => ({
    status,
    count: orders.filter((order) => order.orderStatus === status).length
  }));
  const buyerMap = orders.reduce((map, order) => {
    if (order.orderStatus === 'CANCELLED') return map;
    const key = order.shippingPhoneNumber || order.shippingFullName || order.orderNumber;
    const buyer = map.get(key) || {
      name: order.shippingFullName || 'Customer',
      phone: order.shippingPhoneNumber || '-',
      orders: 0,
      spent: 0,
      items: 0,
      latest: order.placedAt
    };
    buyer.orders += 1;
    buyer.spent += Number(order.grandTotal || 0);
    buyer.items += (order.items || []).reduce((total, item) => total + Number(item.quantity || 0), 0);
    if (order.placedAt && new Date(order.placedAt) > new Date(buyer.latest || 0)) {
      buyer.latest = order.placedAt;
    }
    map.set(key, buyer);
    return map;
  }, new Map());
  const topBuyers = Array.from(buyerMap.values()).sort((a, b) => b.spent - a.spent).slice(0, 6);
  const latestOrders = orders.slice(0, 8);

  return (
    <section className="container page-section admin-dashboard">
      <AdminNav />
      <div className="admin-hero">
        <div>
          <p className="section-kicker">Store control center</p>
          <h1>Admin Dashboard</h1>
        </div>
        <div className="admin-hero-status">
          <CheckCircle2 size={18} />
          <span>Live MySQL data</span>
        </div>
      </div>

      <div className="admin-metrics-grid">
        <div className="admin-metric"><span><IndianRupee size={18} /> Total Sales</span><strong>{currency(stats.totalSales)}</strong></div>
        <div className="admin-metric"><span><ShoppingBag size={18} /> Recent Orders</span><strong>{stats.recentOrders}</strong></div>
        <div className="admin-metric"><span><Clock3 size={18} /> Open Orders</span><strong>{openOrders}</strong></div>
        <div className="admin-metric"><span><Users size={18} /> Active Customers</span><strong>{activeCustomers}</strong></div>
        <div className="admin-metric"><span><Package size={18} /> Items Sold</span><strong>{totalItemsSold}</strong></div>
        <div className="admin-metric"><span><BookOpen size={18} /> Inventory Units</span><strong>{stats.inventoryUnits}</strong></div>
      </div>

      <div className="admin-board-grid">
        <section className="admin-panel">
          <div className="admin-panel-heading">
            <div>
              <p className="section-kicker">Order pipeline</p>
              <h2>Current Status</h2>
            </div>
            {pendingOrders > 0 && <span className="attention-chip"><AlertTriangle size={14} /> {pendingOrders} pending</span>}
          </div>
          <div className="status-stack">
            {statusCounts.map(({ status, count }) => {
              const percent = orders.length ? Math.round((count / orders.length) * 100) : 0;
              return (
                <div className="status-row" key={status}>
                  <div className="status-row-label">
                    <span className={statusClass(status)}>{statusLabels[status]}</span>
                    <strong>{count}</strong>
                  </div>
                  <div className="status-bar"><span style={{ width: `${percent}%` }} /></div>
                </div>
              );
            })}
          </div>
        </section>

        <section className="admin-panel">
          <div className="admin-panel-heading">
            <div>
              <p className="section-kicker">Customers who bought</p>
              <h2>Top Buyers</h2>
            </div>
          </div>
          <div className="buyer-list">
            {topBuyers.length === 0 && <p className="muted-text">No purchases yet.</p>}
            {topBuyers.map((buyer) => (
              <div className="buyer-row" key={`${buyer.phone}-${buyer.name}`}>
                <div>
                  <strong>{buyer.name}</strong>
                  <span>{buyer.phone} | {shortDate(buyer.latest)}</span>
                </div>
                <div>
                  <strong>{currency(buyer.spent)}</strong>
                  <span>{buyer.orders} orders | {buyer.items} books</span>
                </div>
              </div>
            ))}
          </div>
        </section>
      </div>

      <section className="admin-panel">
        <div className="admin-panel-heading">
          <div>
            <p className="section-kicker">Latest activity</p>
            <h2>Recent Orders</h2>
          </div>
          <span className="muted-text">{deliveredOrders} delivered in this view</span>
        </div>
        <div className="admin-table">
          <div className="admin-table-head">
            <span>Order</span>
            <span>Buyer</span>
            <span>Books</span>
            <span>Total</span>
            <span>Status</span>
            <span>Date</span>
          </div>
          {latestOrders.map((order) => (
            <div className="admin-table-row" key={order.orderId}>
              <span>{order.orderNumber}</span>
              <span>{order.shippingFullName}<small>{order.shippingPhoneNumber}</small></span>
              <span>{(order.items || []).reduce((total, item) => total + Number(item.quantity || 0), 0)}</span>
              <strong>{currency(order.grandTotal)}</strong>
              <span className={statusClass(order.orderStatus)}>{statusLabels[order.orderStatus] || order.orderStatus}</span>
              <span>{shortDate(order.placedAt)}</span>
            </div>
          ))}
          {latestOrders.length === 0 && <div className="empty-state">No orders yet.</div>}
        </div>
      </section>
    </section>
  );
}
