import { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import { getCareerById, getCareerPathway } from "../services/api.js";
import Loading from "../components/Loading.jsx";

export default function CareerDetailsPage() {
  const { id } = useParams();
  const [career, setCareer] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [pathway, setPathway] = useState(null);

  useEffect(() => {
    getCareerById(id)
      .then(setCareer)
      .catch(() => setError("We could not find this career."))
      .finally(() => setLoading(false));
    getCareerPathway(id).then(setPathway).catch(() => setPathway(null));
  }, [id]);

  if (loading) return <Loading />;
  if (error) return <p className="error">{error}</p>;

  return (
    <section>
      <Link to="/careers">All careers</Link>
      <h1>{career.careerName}</h1>
      {career.careerFieldName && <p className="badge">{career.careerFieldName}</p>}
      <p className="lead">{career.description}</p>

      <h2>Subjects for Grades 10 to 12</h2>
      <p className="prose">You choose your subjects at the end of Grade 9 and keep them until matric. These are suggested for this career.</p>
     {pathway?.subjects?.length > 0 && (
  <div className="option-list">
    {pathway.subjects.map((s) => <span key={s.name} className="badge">{s.name}</span>)}
  </div>
)}
{pathway?.suggestedSubjectsText
  ? <p className="note">Our source lists: {pathway.suggestedSubjectsText}. Further research needed to confirm.</p>
  : !pathway?.subjects?.length && <p className="note">Further research needed. Check the programme's official page.</p>}
      <p className="note">Requirements differ by institution. Check each programme's official page.</p>

      <h2>Bursaries for {career.careerFieldName || "this field"}</h2>
      {pathway?.bursaries?.length ? (
        <>
          <p className="note">Showing {pathway.bursaries.length} of {pathway.totalBursaries}. Check the funder's official page for requirements and dates.</p>
          {pathway.bursaries.map((b) => (
            <a key={b.id} className="card row" href={b.url} target="_blank" rel="noreferrer">
              <h3>{b.name}</h3><span aria-hidden="true">↗</span>
            </a>
          ))}
        </>
      ) : <p className="note">No bursaries listed for this field yet.</p>}
      <p><Link to="/bursaries">Browse all bursaries</Link></p>
    </section>
  );
}
