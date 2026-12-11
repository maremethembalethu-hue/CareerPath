import { createContext, useContext, useState } from "react";

const LearnerContext = createContext(null);

export function LearnerProvider({ children }) {
  const [grade, setGrade] = useState("");
  const [interests, setInterests] = useState([]); // list of interest ids, e.g. ["sports", "reading"]
  const [customInterest, setCustomInterest] = useState(""); // the "Something else?" text
  const [answers, setAnswers] = useState({}); // { questionId: optionId }

  function toggleInterest(id) {
    setInterests((current) =>
      current.includes(id) ? current.filter((i) => i !== id) : [...current, id]
    );
  }

  function answerQuestion(questionId, optionId) {
    setAnswers((current) => ({ ...current, [questionId]: optionId }));
  }

  function startOver() {
    setGrade("");
    setInterests([]);
    setCustomInterest("");
    setAnswers({});
  }

  const value = {
    grade, setGrade,
    interests, toggleInterest,
    customInterest, setCustomInterest,
    answers, answerQuestion,
    startOver,
  };

  return <LearnerContext.Provider value={value}>{children}</LearnerContext.Provider>;
}

export function useLearner() {
  return useContext(LearnerContext);
}
