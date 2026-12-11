import { Link } from "react-router-dom";

// Use "to" for a link-style button, or "onClick" for a normal button.
export default function Button({ children, to, onClick, disabled, variant = "primary" }) {
  const className = `btn btn-${variant}`;
  if (to && !disabled) {
    return <Link to={to} className={className} onClick={onClick}>{children}</Link>;
  }
  return (
    <button className={className} onClick={onClick} disabled={disabled}>
      {children}
    </button>
  );
}
