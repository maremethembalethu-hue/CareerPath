
import { INTERESTS } from "../data/interests.js";
import { STRENGTH_QUESTIONS } from "../data/strengthQuestions.js";
import { CATEGORY_KEYWORDS } from "./interestMapping.js";

export async function getRecommendations(learner, careers) {
  const weights = collectCategoryWeights(learner);

  const results = careers.map((career) => {
    const text = `${career.careerName || ""} ${career.description || ""}`.toLowerCase();
    let score = 0;
    const reasons = [];

    for (const [category, weight] of Object.entries(weights)) {
      const keywords = CATEGORY_KEYWORDS[category] || [];
      if (keywords.some((word) => text.includes(word))) {
        score += weight;
        reasons.push(`Related to your interest in ${category}`);
      }
    }
    return { career, score, reasons };
  });

  return results
    .filter((r) => r.score > 0)
    .sort((a, b) => b.score - a.score)
    .slice(0, 8)
    .map((r) => ({
      career: r.career,
      matchLevel: r.score >= 4 ? "Strong match" : r.score >= 2 ? "Good match" : "Possible match",
      reasons: r.reasons,
    }));
}

// Turns interests and answers into { category: howManyTimesItAppeared }.
function collectCategoryWeights(learner) {
  const weights = {};
  const add = (categories) => {
    categories.forEach((c) => {
      weights[c] = (weights[c] || 0) + 1;
    });
  };

  INTERESTS.filter((i) => learner.interests.includes(i.id)).forEach((i) => add(i.categories));

  STRENGTH_QUESTIONS.forEach((question) => {
    const chosen = question.options.find((o) => o.id === learner.answers[question.id]);
    if (chosen) add(chosen.categories);
  });

  return weights;
}
