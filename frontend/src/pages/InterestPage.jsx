import { INTERESTS } from "../data/interests.js";
import InterestCard from "../components/InterestCard.jsx";
import ProgressBar from "../components/ProgressBar.jsx";
import Button from "../components/Button.jsx";
import { useLearner } from "../context/LearnerContext.jsx";

export default function InterestPage() {
  const { interests, toggleInterest, customInterest, setCustomInterest } = useLearner();

  return (
    <section>
      <ProgressBar step={1} total={3} />
      <h1>What do you enjoy doing?</h1>
      <p className="lead">
        There are no right or wrong answers. Select as many as you like.
      </p>

      <div className="interest-grid">
        {INTERESTS.map((interest) => (
          <InterestCard
            key={interest.id}
            interest={interest}
            selected={interests.includes(interest.id)}
            onToggle={toggleInterest}
          />
        ))}
      </div>

      <label className="field">
        Something else?
        <input
          type="text"
          value={customInterest}
          onChange={(e) => setCustomInterest(e.target.value)}
          placeholder="Tell us what else you enjoy"
        />
      </label>

      <p className="note">{interests.length} activities selected</p>

      <div className="actions">
        <Button to="/" variant="secondary">Back</Button>
        <Button to="/strengths" disabled={interests.length === 0}>Continue</Button>
      </div>
    </section>
  );
}
