import { STRENGTH_QUESTIONS } from "../data/strengthQuestions.js";
import ProgressBar from "../components/ProgressBar.jsx";
import Button from "../components/Button.jsx";
import { useLearner } from "../context/LearnerContext.jsx";

export default function StrengthsPage() {
  const { answers, answerQuestion } = useLearner();

  return (
    <section>
      <ProgressBar step={2} total={3} />
      <h1>Discover your strengths</h1>
      <p className="lead">A few quick questions about how you like to work and learn.</p>

      {STRENGTH_QUESTIONS.map((question) => (
        <div key={question.id} className="question">
          <h3>{question.text}</h3>
          <div className="option-list">
            {question.options.map((option) => (
              <button
                key={option.id}
                className={`chip ${answers[question.id] === option.id ? "selected" : ""}`}
                onClick={() => answerQuestion(question.id, option.id)}
              >
                {option.label}
              </button>
            ))}
          </div>
        </div>
      ))}

      <div className="actions">
        <Button to="/interests" variant="secondary">Back</Button>
        <Button to="/recommendations">See my careers</Button>
      </div>
    </section>
  );
}
