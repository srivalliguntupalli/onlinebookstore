import { useEffect, useState } from 'react';
import { createCategory, deleteCategory, getAdminCategories, updateCategory } from '../../api/adminApi';
import AdminNav from '../../components/admin/AdminNav.jsx';

export default function ManageCategories() {
  const [categories, setCategories] = useState([]);
  const [form, setForm] = useState({ categoryName: '', description: '', active: true });
  const load = () => getAdminCategories().then((response) => setCategories(response.data));

  useEffect(() => { load(); }, []);

  const submit = (event) => {
    event.preventDefault();
    const action = form.categoryId ? updateCategory(form.categoryId, form) : createCategory(form);
    action.then(() => { setForm({ categoryName: '', description: '', active: true }); load(); });
  };

  return (
    <section className="container page-section">
      <AdminNav />
      <h1>Manage Categories</h1>
      <form className="admin-form" onSubmit={submit}>
        <input className="form-control" placeholder="Category name" value={form.categoryName} onChange={(e) => setForm({ ...form, categoryName: e.target.value })} required />
        <input className="form-control" placeholder="Description" value={form.description || ''} onChange={(e) => setForm({ ...form, description: e.target.value })} />
        <button className="btn btn-primary">{form.categoryId ? 'Update' : 'Add'} Category</button>
      </form>
      <div className="data-list">
        {categories.map((category) => (
          <div className="data-row" key={category.categoryId}>
            <span>{category.categoryName}</span><span>{category.slug}</span>
            <button className="btn btn-outline-primary btn-sm" onClick={() => setForm(category)}>Edit</button>
            <button className="btn btn-outline-danger btn-sm" onClick={() => deleteCategory(category.categoryId).then(load)}>Disable</button>
          </div>
        ))}
      </div>
    </section>
  );
}
