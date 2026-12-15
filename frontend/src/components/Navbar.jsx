import { Link, NavLink } from "react-router-dom";

const TABS = [["/interests", "🧭", "Discover"], ["/careers", "💼", "Careers"],
  ["/institutions", "🏫", "Places"], ["/qualifications", "🎓", "Courses"], ["/bursaries", "💰", "Bursaries"]];

export default function Navbar() {
  return (
    <header className="navbar">
      <Link to="/" className="logo">CareerPath SA</Link>
      <nav className="tabs">
        {TABS.map(([to, icon, name]) => (
          <NavLink key={to} to={to}><span aria-hidden="true">{icon}</span>{name}</NavLink>
        ))}
      </nav>
    </header>
  );
}
