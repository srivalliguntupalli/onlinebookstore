import { createContext, useContext, useEffect, useMemo, useState } from 'react';
import { getProfile, login as loginApi, register as registerApi } from '../api/authApi';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(() => {
    const saved = localStorage.getItem('bookstore_user');
    return saved ? JSON.parse(saved) : null;
  });
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    const token = localStorage.getItem('bookstore_token');
    if (!token) return;
    getProfile()
      .then((response) => {
        setUser(response.data);
        localStorage.setItem('bookstore_user', JSON.stringify(response.data));
      })
      .catch(() => logout());
  }, []);

  const login = async (payload) => {
    setLoading(true);
    try {
      const response = await loginApi(payload);
      localStorage.setItem('bookstore_token', response.data.token);
      localStorage.setItem('bookstore_user', JSON.stringify(response.data.user));
      setUser(response.data.user);
      return response.data.user;
    } finally {
      setLoading(false);
    }
  };

  const register = async (payload) => {
    setLoading(true);
    try {
      const response = await registerApi(payload);
      localStorage.setItem('bookstore_token', response.data.token);
      localStorage.setItem('bookstore_user', JSON.stringify(response.data.user));
      setUser(response.data.user);
      return response.data.user;
    } finally {
      setLoading(false);
    }
  };

  const logout = () => {
    localStorage.removeItem('bookstore_token');
    localStorage.removeItem('bookstore_user');
    setUser(null);
  };

  const value = useMemo(() => ({
    user,
    loading,
    isAuthenticated: Boolean(user),
    isAdmin: user?.roles?.includes('ROLE_ADMIN'),
    login,
    register,
    logout,
    setUser
  }), [user, loading]);

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export const useAuth = () => useContext(AuthContext);
