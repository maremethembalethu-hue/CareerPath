import { useState } from "react";
import { Link, useParams } from "react-router-dom";
import { LESSONS } from "../data/lessons.js";

const KEY = "cp-lessons-done";
const read = () => { try { return JSON.parse(localStorage.getItem(KEY)) || []; } catch { return []; } };
function useDone() {
  const [done, setDone] = useState(read);
  const mark = (id) => {
    const next = [...new Set([...done, id])];
    setDone(next);
    try { localStorage.setItem(KEY, JSON.stringify(next)); } catch { /* storage blocked: ignore */ }
  };
  return [done, mark];
}

export function LearnHub() {
  const [done] = useDone();
  return (
    <section>
      <h1>Learn</h1>
      <p className="lead">Short lessons at your own pace. {done.length} of {LESSONS.length} finished.</p>
      <div className="grid">
        {LESSONS.map((l) => (
          <Link key={l.id} to={`/learn/${l.id}`} className="card lesson">
            <h3>{l.title}</h3>
            <p>{l.summary}</p>
            <p className="note">{l.minutes} min read{done.includes(l.id) ? " · Finished" : ""}</p>
          </Link>
        ))}
      </div>
    </section>
  );
}

function Quiz({ quiz }) {
  const [picked, setPicked] = useState({});
  return quiz.map((item, i) => (
    <div key={i} className="card">
      <h3>Check yourself: {item.q}</h3>
      <div className="option-list">
        {item.options.map((opt, j) => (
          <button key={j} className="chip" onClick={() => setPicked({ ...picked, [i]: j })}>{opt}</button>
        ))}
      </div>
      {picked[i] !== undefined && (
        <p className={picked[i] === item.answer ? "good" : "note"}>
          {picked[i] === item.answer ? "Correct. " : "Not quite. Try another answer. "}{picked[i] === item.answer && item.why}
        </p>
      )}
    </div>
  ));
}

export function Lesson() {
  const { id } = useParams();
  const [done, mark] = useDone();
  const i = LESSONS.findIndex((l) => l.id === id);
  if (i < 0) return <p className="error">We could not find this lesson. <Link to="/learn">All lessons</Link></p>;
  const lesson = LESSONS[i];
  const next = LESSONS[i + 1];
  return (
    <section className="narrow">
      <Link to="/learn">All lessons</Link>
      <h1>{lesson.title}</h1>
      {lesson.body.map((p) => <p key={p} className="prose">{p}</p>)}
      <Quiz quiz={lesson.quiz} />
      <div className="actions">
        <button className="btn btn-primary" disabled={done.includes(id)} onClick={() => mark(id)}>
          {done.includes(id) ? "Finished" : "Mark as finished"}
        </button>
        {next && <Link className="btn btn-secondary" to={`/learn/${next.id}`}>Next lesson</Link>}
      </div>
    </section>
  );
}
