import { createContext, useContext, useState } from "react";

const LearnerContext = createContext(null);

export function LearnerProvider({ children }) {
  const [answers, setAnswers] = useState({}); // { questionId: [optionId, ...] }

  function choose(question, optionId) {
    setAnswers((cur) => {
      const now = cur[question.id] || [];
      if (!question.multi) return { ...cur, [question.id]: [optionId] };
      return { ...cur, [question.id]: now.includes(optionId) ? now.filter((i) => i !== optionId) : [...now, optionId] };
    });
  }

  const startOver = () => setAnswers({});
  return <LearnerContext.Provider value={{ answers, choose, startOver }}>{children}</LearnerContext.Provider>;
}

export const useLearner = () => useContext(LearnerContext);
