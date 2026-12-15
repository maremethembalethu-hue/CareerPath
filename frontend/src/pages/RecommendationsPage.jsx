import { useEffect, useState } from "react";
import { Navigate } from "react-router-dom";
import { getCareers } from "../services/api.js";
import { getRecommendations } from "../recommendation/recommendationEngine.js";
import { useLearner } from "../context/LearnerContext.jsx";
import CareerCard from "../components/CareerCard.jsx";
import Loading from "../components/Loading.jsx";
import ProgressBar from "../components/ProgressBar.jsx";
import Button from "../components/Button.jsx";

export default function RecommendationsPage() {
  const { grade, interests, customInterest, answers, startOver } = useLearner();
  const [results, setResults] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [showAll, setShowAll] = useState(false);

  useEffect(() => {
    async function load() {
      try {
        const careers = await getCareers();                 // 1. careers from Spring Boot
        const learner = { grade, interests, customInterest, answers };
        const recommended = await getRecommendations(learner, careers); // 2. your model
        setResults(recommended);
      } catch (err) {
        setError("We could not load careers right now. Please try again.");
      } finally {
        setLoading(false);
      }
    }
    load();
  }, []);

  // Nothing selected yet, so go back to the first step.
  if (interests.length === 0) {
    return <Navigate to="/interests" replace />;
  }

  return (
    <section>
      <ProgressBar step={3} total={3} />
      <h1>Careers you might enjoy</h1>
      <p className="lead">These are possible directions, not a final decision about your future.</p>

      {loading && <Loading text="Finding careers for you..." />}
      {error && <p className="error">{error}</p>}

      {!loading && !error && results.length === 0 && (
        <p>We could not find a match yet. Try choosing more interests.</p>
      )}

      {results.slice(0, showAll ? results.length : 3).map((r) => (
        <CareerCard
          key={r.career.id}
          career={r.career}
          matchLevel={r.matchLevel}
          reasons={r.reasons}
        />
      ))}

      {!showAll && results.length > 3 && (
        <button className="btn btn-secondary" onClick={() => setShowAll(true)}>Show more careers</button>
      )}
      {results.length > 0 && <p className="note">Good place to pause: pick one career and talk about it with someone you trust.</p>}

      <div className="actions">
        <Button to="/interests" variant="secondary">Change my answers</Button>
        <Button to="/" variant="secondary" onClick={startOver}>Start over</Button>
      </div>
    </section>
  );
}
