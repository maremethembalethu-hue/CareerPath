import { useState } from "react";
import { Link, NavLink, Outlet } from "react-router-dom";

const LINKS = [["/learn", "Learn"], ["/discover", "Discover"], ["/careers", "Careers"],
  ["/institutions", "Institutions"], ["/qualifications", "Courses"], ["/bursaries", "Bursaries"], ["/about", "About"]];

export default function Layout({ wide }) {
  const [open, setOpen] = useState(false);
  return (
    <>
      <header className="site-header">
        <div className="site-bar">
          <Link to="/" className="logo" onClick={() => setOpen(false)}>CareerPath SA</Link>
          <button className="menu-btn" aria-expanded={open} onClick={() => setOpen(!open)}>{open ? "Close" : "Menu"}</button>
          <nav className={`site-nav ${open ? "open" : ""}`}>
            {LINKS.map(([to, name]) => <NavLink key={to} to={to} onClick={() => setOpen(false)}>{name}</NavLink>)}
          </nav>
        </div>
      </header>
      <main className={wide ? "" : "container"}><Outlet /></main>
      <footer className="site-footer">
        <p><strong>CareerPath SA</strong>. Free career guidance for South African learners.</p>
        <p>No account needed. Always check dates and requirements on the official website.</p>
      </footer>
    </>
  );
}
