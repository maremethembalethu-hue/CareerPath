import { Link } from "react-router-dom";

export default function Navbar() {
  return (
    <header className="navbar">
      <Link to="/" className="logo">CareerPath SA</Link>
      <nav>
        <Link to="/interests">Discover</Link>
        <Link to="/bursaries">Bursaries</Link>
      </nav>
    </header>
  );
}
