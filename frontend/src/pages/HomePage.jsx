import Button from "../components/Button.jsx";
import { useLearner } from "../context/LearnerContext.jsx";

const GRADES = ["Grade 9", "Grade 10", "Grade 11", "Grade 12"];

export default function HomePage() {
  const { grade, setGrade } = useLearner();

  return (
    <section>
      <div className="hero">
        <h1>Where could your subjects take you?</h1>
        <p>Start with what you enjoy. Find careers, courses and money to study.</p>
      </div>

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

      <h2>Your road from here</h2>
      <ol className="road">
        <li>Find what you enjoy</li>
        <li>Pick a career to explore</li>
        <li>Choose where and what to study</li>
        <li>Find funding and apply</li>
      </ol>
    </section>
  );
}
