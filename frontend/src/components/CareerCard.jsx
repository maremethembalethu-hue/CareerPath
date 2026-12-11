import { Link } from "react-router-dom";

export default function CareerCard({ career, matchLevel, reasons = [] }) {
  return (
    <div className="card">
      <h3>{career.careerName}</h3>
      {matchLevel && <span className="badge">{matchLevel}</span>}
      {career.description && <p>{career.description}</p>}
      {reasons.length > 0 && (
        <ul className="reasons">
          {reasons.map((reason) => (
            <li key={reason}>{reason}</li>
          ))}
        </ul>
      )}
      <Link to={`/careers/${career.id}`} className="btn btn-secondary">
        Explore this career
      </Link>
    </div>
  );
}
