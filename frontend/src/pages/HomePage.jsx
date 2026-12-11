import Button from "../components/Button.jsx";
import { useLearner } from "../context/LearnerContext.jsx";

const GRADES = ["Grade 9", "Grade 10", "Grade 11", "Grade 12"];

export default function HomePage() {
  const { grade, setGrade } = useLearner();

  return (
    <section>
      <h1>Let's discover your future!</h1>
      <p className="lead">Discover what you love. Explore what you could become.</p>

      <h2>Which grade are you in?</h2>
      <div className="grade-row">
        {GRADES.map((g) => (
          <button
            key={g}
            className={`chip ${grade === g ? "selected" : ""}`}
            onClick={() => setGrade(g)}
          >
            {g}
          </button>
        ))}
      </div>

      <div className="actions">
        <Button to="/interests">Discover my career</Button>
        <Button to="/bursaries" variant="secondary">Explore bursaries</Button>
      </div>

      <p className="note">No account needed. Your answers stay in your browser.</p>
    </section>
  );
}
