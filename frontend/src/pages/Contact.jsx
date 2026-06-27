export default function Contact() {
  return (
    <section className="container page-section narrow-page">
      <h1>Contact</h1>
      <form className="app-form">
        <label>Name<input className="form-control" /></label>
        <label>Email<input className="form-control" type="email" /></label>
        <label>Message<textarea className="form-control" rows="5" /></label>
        <button className="btn btn-primary" type="button">Send Message</button>
      </form>
    </section>
  );
}
