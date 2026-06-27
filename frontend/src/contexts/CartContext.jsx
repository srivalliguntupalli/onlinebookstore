import { createContext, useContext, useMemo, useState } from 'react';
import { addToCart as addToCartApi, getCart as getCartApi } from '../api/cartApi';
import { useAuth } from './AuthContext.jsx';

const CartContext = createContext(null);

export function CartProvider({ children }) {
  const { isAuthenticated } = useAuth();
  const [cart, setCart] = useState(null);

  const refreshCart = async () => {
    if (!isAuthenticated) return null;
    const response = await getCartApi();
    setCart(response.data);
    return response.data;
  };

  const addToCart = async (bookId, quantity = 1) => {
    const response = await addToCartApi({ bookId, quantity });
    setCart(response.data);
    return response.data;
  };

  const value = useMemo(() => ({
    cart,
    itemCount: cart?.items?.reduce((sum, item) => sum + item.quantity, 0) || 0,
    refreshCart,
    addToCart,
    setCart
  }), [cart, isAuthenticated]);

  return <CartContext.Provider value={value}>{children}</CartContext.Provider>;
}

export const useCart = () => useContext(CartContext);
