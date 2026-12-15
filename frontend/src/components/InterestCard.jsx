const EMOJI = { sports: "⚽", reading: "📚", drawing: "🎨", helping: "🤝", computers: "💻", building: "🔧",
  maths: "➗", science: "🔬", animals: "🐾", music: "🎵", business: "🛒", nature: "🌿" };

export default function InterestCard({ interest, selected, onToggle }) {
  return (
    <button
      type="button"
      className={`interest-card ${selected ? "selected" : ""}`}
      onClick={() => onToggle(interest.id)}
      aria-pressed={selected}
    >
      <span className="emoji" aria-hidden="true">{EMOJI[interest.id]}</span>
      <span>{interest.label}</span>
    </button>
  );
}
