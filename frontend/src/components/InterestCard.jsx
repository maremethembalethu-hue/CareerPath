export default function InterestCard({ interest, selected, onToggle }) {
  return (
    <button
      type="button"
      className={`interest-card ${selected ? "selected" : ""}`}
      onClick={() => onToggle(interest.id)}
      aria-pressed={selected}
    >
      <span>{interest.label}</span>
    </button>
  );
}
