import { Route, Routes } from 'react-router-dom';
import MainLayout from '../components/layout/MainLayout.jsx';
import ProtectedRoute from './ProtectedRoute.jsx';
import Home from '../pages/Home.jsx';
import About from '../pages/About.jsx';
import Contact from '../pages/Contact.jsx';
import Login from '../pages/auth/Login.jsx';
import Register from '../pages/auth/Register.jsx';
import ForgotPassword from '../pages/auth/ForgotPassword.jsx';
import BookListing from '../pages/books/BookListing.jsx';
import SearchResults from '../pages/books/SearchResults.jsx';
import BookDetails from '../pages/books/BookDetails.jsx';
import Cart from '../pages/cart/Cart.jsx';
import Checkout from '../pages/checkout/Checkout.jsx';
import Wishlist from '../pages/Wishlist.jsx';
import OrderHistory from '../pages/orders/OrderHistory.jsx';
import OrderTracking from '../pages/orders/OrderTracking.jsx';
import Invoice from '../pages/orders/Invoice.jsx';
import Profile from '../pages/user/Profile.jsx';
import AdminDashboard from '../pages/admin/AdminDashboard.jsx';
import ManageBooks from '../pages/admin/ManageBooks.jsx';
import ManageCategories from '../pages/admin/ManageCategories.jsx';
import ManageUsers from '../pages/admin/ManageUsers.jsx';
import ManageOrders from '../pages/admin/ManageOrders.jsx';
import ErrorPage from '../pages/errors/ErrorPage.jsx';
import NotFound from '../pages/errors/NotFound.jsx';

export default function AppRoutes() {
  return (
    <Routes>
      <Route element={<MainLayout />}>
        <Route path="/" element={<Home />} />
        <Route path="/about" element={<About />} />
        <Route path="/contact" element={<Contact />} />
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />
        <Route path="/forgot-password" element={<ForgotPassword />} />
        <Route path="/books" element={<BookListing />} />
        <Route path="/search" element={<SearchResults />} />
        <Route path="/books/:bookId" element={<BookDetails />} />
        <Route path="/error" element={<ErrorPage />} />

        <Route element={<ProtectedRoute />}>
          <Route path="/cart" element={<Cart />} />
          <Route path="/checkout" element={<Checkout />} />
          <Route path="/wishlist" element={<Wishlist />} />
          <Route path="/orders" element={<OrderHistory />} />
          <Route path="/orders/:orderNumber" element={<OrderTracking />} />
          <Route path="/orders/:orderNumber/invoice" element={<Invoice />} />
          <Route path="/profile" element={<Profile />} />
        </Route>

        <Route element={<ProtectedRoute adminOnly />}>
          <Route path="/admin" element={<AdminDashboard />} />
          <Route path="/admin/books" element={<ManageBooks />} />
          <Route path="/admin/categories" element={<ManageCategories />} />
          <Route path="/admin/users" element={<ManageUsers />} />
          <Route path="/admin/orders" element={<ManageOrders />} />
        </Route>

        <Route path="*" element={<NotFound />} />
      </Route>
    </Routes>
  );
}
