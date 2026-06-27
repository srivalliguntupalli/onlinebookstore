import { useEffect, useState } from 'react';
import { Link, useParams } from 'react-router-dom';
import { CheckCircle2, ClipboardList, FileText, PackageCheck, Truck } from 'lucide-react';
import { getOrder } from '../../api/orderApi';
import Loading from '../../components/common/Loading.jsx';
import { currency, shortDate } from '../../utils/formatters.js';

const steps = ['PENDING', 'CONFIRMED', 'SHIPPED', 'DELIVERED'];

const statusLabels = {
  PENDING: 'Order Placed',
  CONFIRMED: 'Confirmed',
  SHIPPED: 'Shipped',
  DELIVERED: 'Delivered'
};

const statusClass = (status) => `status-pill status-${String(status || '').toLowerCase()}`;

export default function OrderTracking() {
  const { orderNumber } = useParams();
  const [order, setOrder] = useState(null);

  useEffect(() => {
    getOrder(orderNumber).then((response) => setOrder(response.data));
  }, [orderNumber]);

  if (!order) return <Loading />;

  const currentStep = order.orderStatus === 'CANCELLED' ? -1 : steps.indexOf(order.orderStatus);
  const itemCount = (order.items || []).reduce((total, item) => total + Number(item.quantity || 0), 0);

  return (
    <section className="container page-section order-tracking-page">
      <div className="section-heading">
        <div>
          <p className="section-kicker">Live order status</p>
          <h1>Track Order</h1>
        </div>
        <Link className="btn btn-outline-primary" to={`/orders/${order.orderNumber}/invoice`}><FileText size={18} /> Invoice</Link>
      </div>

      <div className="tracking-hero">
        <div>
          <span className={statusClass(order.orderStatus)}>{order.orderStatus}</span>
          <h2>{order.orderNumber}</h2>
          <p>Placed on {shortDate(order.placedAt)} | {itemCount} books | {currency(order.grandTotal)}</p>
        </div>
        <div className="tracking-code">
          <Truck size={20} />
          <span>Tracking Number</span>
          <strong>{order.trackingNumber || 'Not assigned by admin yet'}</strong>
        </div>
      </div>

      <div className={`tracking-timeline ${order.orderStatus === 'CANCELLED' ? 'is-cancelled' : ''}`}>
        {order.orderStatus === 'CANCELLED' ? (
          <div className="tracking-step active"><ClipboardList size={20} /><span>Order Cancelled</span></div>
        ) : (
          steps.map((step, index) => (
            <div className={`tracking-step ${index <= currentStep ? 'active' : ''}`} key={step}>
              {index <= currentStep ? <CheckCircle2 size={20} /> : <PackageCheck size={20} />}
              <span>{statusLabels[step]}</span>
            </div>
          ))
        )}
      </div>

      <div className="order-panel tracking-details">
        <p><span>Customer</span><strong>{order.shippingFullName}</strong></p>
        <p><span>Phone</span><strong>{order.shippingPhoneNumber}</strong></p>
        <p><span>Delivery Address</span><strong>{order.shippingAddressLine1}, {order.shippingCity}, {order.shippingState} - {order.shippingPincode}</strong></p>
        <p><span>Payment</span><strong>{order.payment?.paymentMethod || '-'}</strong></p>
      </div>

      <h2>Items in this order</h2>
      <div className="data-list">
        {order.items.map((item) => (
          <div className="data-row" key={item.orderItemId}>
            <span>{item.bookTitle}</span>
            <span>{item.bookAuthor}</span>
            <span>{item.quantity} x {currency(item.unitPrice)}</span>
            <strong>{currency(item.lineTotal)}</strong>
          </div>
        ))}
      </div>
    </section>
  );
}
