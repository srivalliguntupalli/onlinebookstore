export default function About() {
  return (
    <section className="container page-section narrow-page">
      <h1>About</h1>
      <p>
        Online Book Store Management System is a complete Java full stack project for browsing books,
        managing carts, placing orders, reviewing books, and administering bookstore inventory.
      </p>
      <div className="info-grid">
        <div><strong>Frontend</strong><span>React, JavaScript, Bootstrap</span></div>
        <div><strong>Backend</strong><span>Spring Boot REST APIs</span></div>
        <div><strong>Database</strong><span>MySQL relational schema</span></div>
      </div>
    </section>
  );
}
