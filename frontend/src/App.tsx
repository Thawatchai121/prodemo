import { BrowserRouter, Routes, Route, Link, useLocation } from "react-router-dom";
import { useState, useEffect } from "react";
import axios from "axios";
import "./App.css";

interface Product {
  id: number;
  categoryId: number; 
  name: string;
  description: string;
  price: number;
  stock: number;
}
interface Category {
  id: number;
  name: string;
  description: string;
}
interface CartItem {
  product: Product;
  quantity: number;
}
interface Transaction {
  id: number;
  productName: string;
  quantity: number;
  totalPrice: number;
  transactionDate: string;
}

// ==========================================
// 🛒 1. หน้าร้านค้า (POS System) 
// ==========================================
function Shop() {
  const [products, setProducts] = useState<Product[]>([]);
  const [categories, setCategories] = useState<Category[]>([]);
  const [selectedCategory, setSelectedCategory] = useState<number | "all">("all");
  const [cart, setCart] = useState<CartItem[]>([]);
  const [userMoney, setUserMoney] = useState<number>(0);

  useEffect(() => {
    axios.get("http://localhost:8080/api/products").then(res => setProducts(res.data));
    axios.get("http://localhost:8080/api/categories").then(res => setCategories(res.data));
  }, []);

  const addToCart = (p: Product) => {
    if (p.stock <= 0) return;
    setCart((prev) => {
      const existing = prev.find(item => item.product.id === p.id);
      if (existing) {
        if (existing.quantity + 1 > p.stock) { alert(`❌ สต็อกไม่พอ! ${p.name} มีแค่ ${p.stock}`); return prev; }
        return prev.map(item => item.product.id === p.id ? { ...item, quantity: item.quantity + 1 } : item);
      }
      return [...prev, { product: p, quantity: 1 }];
    });
  };

  const removeFromCart = (id: number) => setCart(cart.filter(item => item.product.id !== id));
  const totalPrice = cart.reduce((sum, item) => sum + (item.product.price * item.quantity), 0);

  const handleCheckout = async () => {
    if (cart.length === 0) return alert("🛒 ตะกร้าว่างเปล่าครับ");
    if (userMoney < totalPrice) return alert(`❌ เงินไม่พอ! ขาดอีก ${totalPrice - userMoney} ฿`);

    try {
      for (const item of cart) {
        await axios.post("http://localhost:8080/api/products/buy", {
          productId: item.product.id, quantity: item.quantity, userMoney: item.product.price * item.quantity
        });
      }
      alert(`✅ ชำระเงินสำเร็จ!\nยอดรวม: ${totalPrice} ฿\nรับเงินมา: ${userMoney} ฿\n💵 เงินทอน: ${userMoney - totalPrice} ฿`);
      setCart([]); setUserMoney(0);
      const res = await axios.get("http://localhost:8080/api/products");
      setProducts(res.data);
    } catch (error) { alert("❌ เกิดข้อผิดพลาดในการชำระเงิน"); }
  };

  const filteredProducts = selectedCategory === "all" ? products : products.filter(p => p.categoryId === selectedCategory);

  return (
    <div className="shop-layout">
      {/* ฝั่งซ้าย: สินค้า */}
      <div>
        <div className="category-filter">
        {/* --- categories --- <button onClick={() => setSelectedCategory("all")} className={`category-btn ${selectedCategory === "all" ? "active" : ""}`}>🌟 ทั้งหมด</button>
          {categories.map(cat => (
            <button key={cat.id} onClick={() => setSelectedCategory(cat.id)} className={`category-btn ${selectedCategory === cat.id ? "active" : ""}`}>{cat.name}</button>
          ))*/}
        </div>
        <div className="product-grid">
          {filteredProducts.map(p => (
            <div key={p.id} onClick={() => addToCart(p)} className={`product-card ${p.stock === 0 ? "out-of-stock" : ""}`}>
              <h3 className="product-title">{p.name}</h3>
              <p className="text-muted">{p.description}</p>
              <h2 className="product-price">{p.price} ฿</h2>
              <span className={`stock-badge ${p.stock > 0 ? "in-stock" : "out-of-stock"}`}>
                {p.stock > 0 ? `📦 เหลือ ${p.stock}` : "❌ สินค้าหมด"}
              </span>
            </div>
          ))}
        </div>
      </div>

      {/* ฝั่งขวา: ตะกร้าบิล */}
      <div className="cart-sidebar">
        <h2 className="cart-title">🧾 ตะกร้าสินค้า</h2>
        <div className="cart-items">
          {cart.length === 0 ? <p className="text-muted text-center" style={{marginTop: '2rem'}}>ยังไม่มีสินค้าในตะกร้า</p> :
            cart.map((item, i) => (
              <div key={i} className="cart-item">
                <div><h4 style={{ margin: 0 }}>{item.product.name}</h4><small className="text-muted">{item.quantity} x {item.product.price} ฿</small></div>
                <div style={{ display: "flex", alignItems: "center", gap: "10px" }}>
                  <strong style={{ fontSize: "1.1rem" }}>{item.quantity * item.product.price} ฿</strong>
                  <button onClick={() => removeFromCart(item.product.id)} className="btn btn-danger btn-icon">X</button>
                </div>
              </div>
            ))
          }
        </div>
        <div className="cart-summary">
          <div style={{ display: "flex", justifyContent: "space-between", marginBottom: '1rem' }}>
            <span style={{ fontSize: '1.1rem', fontWeight: 600 }}>ยอดรวมสุทธิ:</span>
            <span className="total-price">{totalPrice} ฿</span>
          </div>
          <input type="number" placeholder="รับเงินมา (บาท)" value={userMoney || ""} onChange={(e) => setUserMoney(Number(e.target.value))} className="money-input" />
        </div>
        <button onClick={handleCheckout} disabled={cart.length === 0} className="btn btn-primary" style={{ width: "100%", fontSize: "1.2rem" }}>
          💵 ชำระเงิน
        </button>
      </div>
    </div>
  );
}

// ==========================================
// 📦 2. หน้าคลังสินค้า (Inventory) - ดีไซน์ใหม่
// ==========================================
function Inventory() {
  const [products, setProducts] = useState<Product[]>([]);
  const [isAdding, setIsAdding] = useState(false);
  const [editId, setEditId] = useState<number | null>(null);
  const [formData, setFormData] = useState({ categoryId: 1, name: "", description: "", price: 0, stock: 0 });

  useEffect(() => { fetchProducts(); }, []);
  const fetchProducts = async () => { const res = await axios.get("http://localhost:8080/api/products"); setProducts(res.data); };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      if (editId) { await axios.put(`http://localhost:8080/api/products/update/${editId}`, formData); }
      else { await axios.post("http://localhost:8080/api/products/create", formData); }
      setIsAdding(false); setEditId(null); fetchProducts();
      setFormData({ categoryId: 1, name: "", description: "", price: 0, stock: 0 });
    } catch (error) { alert("เกิดข้อผิดพลาด"); }
  };

  const handleEditClick = (p: Product) => {
    setEditId(p.id);
    setFormData({ categoryId: p.categoryId, name: p.name, description: p.description, price: p.price, stock: p.stock });
    setIsAdding(true);
  };
  const handleDelete = async (id: number) => { if (window.confirm("แน่ใจหรือไม่ที่จะลบ?")) { await axios.delete(`http://localhost:8080/api/products/delete/${id}`); fetchProducts(); }};

  return (
    <div className="card">
      <div className="card-header">
        <h2 style={{ margin: 0 }}>📦 จัดการคลังสินค้า</h2>
        <button onClick={() => { setIsAdding(!isAdding); setEditId(null); setFormData({ categoryId: 1, name: "", description: "", price: 0, stock: 0 }); }} className={`btn ${isAdding ? "btn-danger" : "btn-primary"}`}>
          {isAdding ? "❌ ยกเลิก" : "➕ เพิ่มสินค้าใหม่"}
        </button>
      </div>

      {isAdding && (
        <form onSubmit={handleSubmit} style={{ background: "#F9FAFB", padding: "1.5rem", borderRadius: "1rem", marginBottom: "2rem" }}>
          <h3 style={{ marginTop: 0, color: editId ? "var(--warning-color)" : "var(--primary-color)" }}>{editId ? "✏️ แก้ไขข้อมูลสินค้า" : "✨ เพิ่มสินค้าใหม่"}</h3>
          <div className="form-grid">
            <input type="text" placeholder="ชื่อสินค้า" required value={formData.name} onChange={e => setFormData({...formData, name: e.target.value})} className="form-input" />
            <input type="text" placeholder="รายละเอียด" value={formData.description} onChange={e => setFormData({...formData, description: e.target.value})} className="form-input" />
            <input type="number" placeholder="ราคา" required value={formData.price} onChange={e => setFormData({...formData, price: Number(e.target.value)})} className="form-input" />
            <input type="number" placeholder="สต็อก" required value={formData.stock} onChange={e => setFormData({...formData, stock: Number(e.target.value)})} className="form-input" />
          </div>
          <button type="submit" className={`btn ${editId ? "btn-warning" : "btn-success"}`} style={{marginTop: '1rem'}}>
            {editId ? "💾 บันทึกการแก้ไข" : "💾 บันทึกสินค้าใหม่"}
          </button>
        </form>
      )}

      <table className="styled-table">
        <thead>
          <tr>
            <th style={{borderRadius: "0.5rem 0 0 0"}}>ID</th>
            <th>ชื่อสินค้า</th>
            <th>ราคา</th>
            <th>สถานะสต็อก</th>
            <th style={{borderRadius: "0 0.5rem 0 0", textAlign: 'center'}}>จัดการ</th>
          </tr>
        </thead>
        <tbody>
          {products.map(p => (
            <tr key={p.id}>
              <td>#{p.id}</td>
              <td><strong>{p.name}</strong><br/><small className="text-muted">{p.description}</small></td>
              <td style={{ color: "var(--primary-color)", fontWeight: "bold" }}>{p.price} ฿</td>
              <td><span className={`stock-badge ${p.stock > 0 ? "in-stock" : "out-of-stock"}`}>{p.stock} ชิ้น</span></td>
              <td style={{textAlign: 'center'}}>
                <button onClick={() => handleEditClick(p)} className="btn btn-warning btn-icon" style={{ marginRight: "0.5rem" }}>✏️</button>
                <button onClick={() => handleDelete(p.id)} className="btn btn-danger btn-icon">🗑️</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

// ==========================================
// 📜 3. หน้าประวัติการขาย (Dashboard) - ดีไซน์ใหม่
// ==========================================
function History() {
  const [transactions, setTransactions] = useState<Transaction[]>([]);

  useEffect(() => {
    axios.get("http://localhost:8080/api/transactions").then(res => {
      setTransactions(res.data.sort((a: Transaction, b: Transaction) => b.id - a.id));
    });
  }, []);

  const totalSalesAmount = transactions.reduce((sum, t) => sum + t.totalPrice, 0);
  const totalItemsSold = transactions.reduce((sum, t) => sum + t.quantity, 0);

  return (
    <div>
      <div className="dashboard-grid">
        <div className="dashboard-card" style={{ background: "linear-gradient(135deg, #4F46E5, #818CF8)" }}>
          <h3>💰 ยอดขายรวม</h3>
          <h1>{totalSalesAmount.toLocaleString()} ฿</h1>
        </div>
        <div className="dashboard-card" style={{ background: "linear-gradient(135deg, #059669, #34D399)" }}>
          <h3>📦 สินค้าที่ขายแล้ว</h3>
          <h1>{totalItemsSold.toLocaleString()} ชิ้น</h1>
        </div>
        <div className="dashboard-card" style={{ background: "linear-gradient(135deg, #7C3AED, #A78BFA)" }}>
          <h3>🧾 จำนวนบิลทั้งหมด</h3>
          <h1>{transactions.length} บิล</h1>
        </div>
      </div>

      <div className="card">
        <h2 style={{ marginTop: 0, marginBottom: "1.5rem" }}>📜 รายการประวัติบิลย้อนหลัง</h2>
        <table className="styled-table">
          <thead>
            <tr>
              <th style={{borderRadius: "0.5rem 0 0 0"}}>บิล #</th>
              <th>วัน-เวลา</th>
              <th>สินค้า</th>
              <th>จำนวน</th>
              <th style={{borderRadius: "0 0.5rem 0 0"}}>ยอดสุทธิ</th>
            </tr>
          </thead>
          <tbody>
            {transactions.map(t => (
              <tr key={t.id}>
                <td className="text-muted">#{t.id}</td>
                <td>{new Date(t.transactionDate).toLocaleString("th-TH")}</td>
                <td><strong>{t.productName}</strong></td>
                <td>{t.quantity} ชิ้น</td>
                <td style={{ color: "var(--secondary-color)", fontWeight: "bold" }}>+{t.totalPrice} ฿</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

// ==========================================
// 🏠 โครงสร้างหลักของเว็บ (App) - ดีไซน์ใหม่
// ==========================================
function App() {
  const location = useLocation();
  return (
    <div>
      <nav className="navbar">
        <h1 className="navbar-brand">🚀 My POS Pro</h1>
        <div className="nav-links">
          <Link to="/" className={`nav-link ${location.pathname === "/" ? "active" : ""}`}>🛒 หน้าร้านค้า</Link>
          <Link to="/inventory" className={`nav-link ${location.pathname === "/inventory" ? "active" : ""}`}>📦 คลังสินค้า</Link>
          <Link to="/history" className={`nav-link ${location.pathname === "/history" ? "active" : ""}`}>📊 ยอดขาย & ประวัติ</Link>
        </div>
      </nav>
      <div className="main-container">
        <Routes>
          <Route path="/" element={<Shop />} />
          <Route path="/inventory" element={<Inventory />} />
          <Route path="/history" element={<History />} />
        </Routes>
      </div>
    </div>
  );
}

// ต้องมี BrowserRouter ครอบ App อีกทีเพื่อให้ useLocation ทำงานได้
function AppWrapper() {
  return (
    <BrowserRouter>
      <App />
    </BrowserRouter>
  );
}
export default AppWrapper;