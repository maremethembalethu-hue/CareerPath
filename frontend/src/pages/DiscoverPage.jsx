import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { QUESTIONS } from "../data/assessment.js";
import { useLearner } from "../context/LearnerContext.jsx";
import ProgressBar from "../components/ProgressBar.jsx";

export default function DiscoverPage() {
  const [step, setStep] = useState(0);
  const { answers, choose } = useLearner();
  const navigate = useNavigate();
  const q = QUESTIONS[step];
  const picked = answers[q.id] || [];
  const last = step === QUESTIONS.length - 1;

  return (
    <section className="narrow">
      <ProgressBar step={step + 1} total={QUESTIONS.length} />
      <h1>{q.title}</h1>
      <p className="lead">{q.help}</p>
      <div className="option-grid">
        {q.options.map((opt) => (
          <button key={opt.id} type="button" aria-pressed={picked.includes(opt.id)}
            className={`chip ${picked.includes(opt.id) ? "selected" : ""}`} onClick={() => choose(q, opt.id)}>
            {opt.label}
          </button>
        ))}
      </div>
      <div className="actions">
        {step > 0 && <button className="btn btn-secondary" onClick={() => setStep(step - 1)}>Back</button>}
        <button className="btn btn-primary" disabled={q.required && picked.length === 0}
          onClick={() => (last ? navigate("/recommendations") : setStep(step + 1))}>
          {last ? "See my careers" : "Next"}
        </button>
      </div>
      <p className="note">You can retake this any time. Your answers stay in your browser.</p>
    </section>
  );
}
