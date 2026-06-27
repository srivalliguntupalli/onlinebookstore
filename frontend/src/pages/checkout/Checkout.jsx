import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { checkout } from '../../api/orderApi';
import { paymentMethods } from '../../utils/constants.js';

export default function Checkout() {
  const navigate = useNavigate();
  const [form, setForm] = useState({
    shippingFullName: '',
    shippingPhoneNumber: '',
    shippingAddressLine1: '',
    shippingAddressLine2: '',
    shippingCity: '',
    shippingState: '',
    shippingCountry: 'India',
    shippingPincode: '',
    orderNotes: '',
    paymentMethod: 'CASH_ON_DELIVERY'
  });

  const submit = async (event) => {
    event.preventDefault();
    const response = await checkout(form);
    navigate(`/orders/${response.data.orderNumber}`);
  };

  return (
    <section className="container page-section narrow-page">
      <h1>Checkout</h1>
      <form className="app-form" onSubmit={submit}>
        {Object.entries(form).filter(([key]) => key !== 'paymentMethod').map(([key, value]) => (
          <label key={key}>{key.replaceAll(/([A-Z])/g, ' $1')}<input className="form-control" value={value} onChange={(e) => setForm({ ...form, [key]: e.target.value })} required={['shippingAddressLine2', 'orderNotes'].includes(key) === false} /></label>
        ))}
        <label>Payment Method
          <select className="form-select" value={form.paymentMethod} onChange={(e) => setForm({ ...form, paymentMethod: e.target.value })}>
            {paymentMethods.map((method) => <option key={method.value} value={method.value}>{method.label}</option>)}
          </select>
        </label>
        <button className="btn btn-primary">Place Order</button>
      </form>
    </section>
  );
}
