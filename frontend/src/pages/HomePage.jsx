import { Link } from "react-router-dom";
import { LESSONS } from "../data/lessons.js";

const WAYS = [
  ["/learn", "Learn the basics", "Short lessons on subjects, APS and bursaries."],
  ["/discover", "Find your direction", "Answer five quick questions and see careers that fit you."],
  ["/institutions", "Explore where to study", "Browse institutions, courses and bursaries."],
];

export default function HomePage() {
  return (
    <>
      <section className="band hero-band">
        <div className="wrap hero-grid">
          <div>
            <h1>Plan your future, one lesson at a time.</h1>
            <p className="lead-on-dark">Learn how subjects, marks and funding work, then find careers that fit what you enjoy. Free, with no account.</p>
            <div className="actions">
              <Link to="/discover" className="btn btn-accent">I don't know what career I want</Link>
              <Link to="/learn" className="btn btn-ghost">Start learning</Link>
            </div>
          </div>
          <div className="course-card">
            <h2>Start here</h2>
            {LESSONS.map((l) => <Link key={l.id} to={`/learn/${l.id}`}><span>{l.title}</span><small>{l.minutes} min</small></Link>)}
          </div>
        </div>
      </section>
      <section className="band">
        <div className="wrap">
          <h2>Three ways to begin</h2>
          <div className="grid three">
            {WAYS.map(([to, title, text]) => (
              <Link key={to} to={to} className="card lesson"><h3>{title}</h3><p>{text}</p></Link>
            ))}
          </div>
        </div>
      </section>
      <section className="band alt">
        <div className="wrap">
          <h2>Built for every learner</h2>
          <p className="prose">Light pages that work on a phone with little data, and nothing to sign up for. Your answers stay in your browser.</p>
        </div>
      </section>
    </>
  );
}
