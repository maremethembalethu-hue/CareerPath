import { QUESTIONS } from "../data/assessment.js";
import { CATEGORY_KEYWORDS } from "./interestMapping.js";

export const TYPES = {
  R: { name: "Realistic", blurb: "hands-on and practical" }, I: { name: "Investigative", blurb: "curious and analytical" },
  A: { name: "Artistic", blurb: "creative" }, S: { name: "Social", blurb: "helping and teaching" },
  E: { name: "Enterprising", blurb: "leading and persuading" }, C: { name: "Conventional", blurb: "organised and accurate" },
};
const CATEGORIES = {
  R: ["practical", "engineering", "physical", "nature", "animals"], I: ["science", "research", "problem-solving", "technology"],
  A: ["creativity", "design", "performing", "language"], S: ["social", "care", "support", "communication"],
  E: ["business", "communication", "teamwork"], C: ["numbers", "business"],
};

export function scoreTypes(answers) {
  const score = { R: 0, I: 0, A: 0, S: 0, E: 0, C: 0 };
  QUESTIONS.forEach((q) => (answers[q.id] || []).forEach((id) => {
    q.options.find((opt) => opt.id === id)?.riasec.forEach((l) => { score[l] += q.negative ? -0.5 : 1; });
  }));
  return score;
}

export async function getRecommendations(learner, careers) {
  const score = scoreTypes(learner.answers);
  const total = Object.values(score).reduce((s, v) => s + Math.max(v, 0), 0) || 1;

  return careers.map((career) => {
    const text = `${career.careerName || ""} ${career.description || ""} ${career.careerFieldName || ""}`.toLowerCase();
    let points = 0;
    const reasons = [];
    for (const [letter, value] of Object.entries(score)) {
      const hit = value > 0 && CATEGORIES[letter].some((c) => (CATEGORY_KEYWORDS[c] || []).some((w) => text.includes(w)));
      if (hit) { points += value; reasons.push(`Fits your ${TYPES[letter].name.toLowerCase()} side (${TYPES[letter].blurb})`); }
    }
    return { career, points, reasons };
  })
    .filter((r) => r.points > 0)
    .sort((a, b) => b.points - a.points)
    .slice(0, 9)
    .map(({ career, points, reasons }) => ({
      career, reasons,
      matchLevel: points / total >= 0.5 ? "Strong match" : points / total >= 0.25 ? "Good match" : "Possible match",
    }));
}
