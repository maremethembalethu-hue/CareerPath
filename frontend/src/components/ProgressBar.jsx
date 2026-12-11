export default function ProgressBar({ step, total }) {
  const percent = (step / total) * 100;
  return (
    <div>
      <p className="step-label">Step {step} of {total}</p>
      <div className="progress">
        <div className="progress-fill" style={{ width: `${percent}%` }} />
      </div>
    </div>
  );
}
