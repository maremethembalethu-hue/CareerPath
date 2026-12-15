import { useEffect, useState } from "react";
import { Navigate, Link } from "react-router-dom";
import { getCareers } from "../services/api.js";
import { getRecommendations, scoreTypes, TYPES } from "../recommendation/recommendationEngine.js";
import { useLearner } from "../context/LearnerContext.jsx";
import CareerCard from "../components/CareerCard.jsx";
import Loading from "../components/Loading.jsx";

export default function RecommendationsPage() {
  const { answers, startOver } = useLearner();
  const [results, setResults] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [showAll, setShowAll] = useState(false);

  useEffect(() => {
    getCareers()
      .then((careers) => getRecommendations({ answers }, careers))
      .then(setResults)
      .catch(() => setError("We could not load careers right now. Please try again."))
      .finally(() => setLoading(false));
  }, []);

  if (!answers.interests?.length) return <Navigate to="/discover" replace />;
  const top = Object.entries(scoreTypes(answers)).sort((a, b) => b[1] - a[1]).slice(0, 3).filter(([, v]) => v > 0);

  return (
    <section className="narrow">
      <h1>Your career interests</h1>
      <p className="lead">These are places to start exploring, not a final decision about your future.</p>
      <div className="card">
        <h3>Your strongest types</h3>
        {top.map(([l]) => <p key={l}><strong>{TYPES[l].name}:</strong> {TYPES[l].blurb}</p>)}
        <Link to="/learn/interests">Learn what these types mean</Link>
      </div>
      <h2>Careers to explore</h2>
      {loading && <Loading text="Finding careers for you..." />}
      {error && <p className="error">{error}</p>}
      {!loading && !error && results.length === 0 && <p>No match yet. Try choosing more answers.</p>}
      {results.slice(0, showAll ? 9 : 3).map((r) => (
        <CareerCard key={r.career.id} career={r.career} matchLevel={r.matchLevel} reasons={r.reasons} />
      ))}
      {!showAll && results.length > 3 && <button className="btn btn-secondary" onClick={() => setShowAll(true)}>Show more careers</button>}
      <div className="actions">
        <Link className="btn btn-secondary" to="/discover">Change my answers</Link>
        <Link className="btn btn-secondary" to="/" onClick={startOver}>Start over</Link>
      </div>
    </section>
  );
}
