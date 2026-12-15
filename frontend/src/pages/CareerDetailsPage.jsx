import { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import { getCareerById } from "../services/api.js";
import Loading from "../components/Loading.jsx";

export default function CareerDetailsPage() {
  const { id } = useParams();
  const [career, setCareer] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    getCareerById(id)
      .then(setCareer)
      .catch(() => setError("We could not find this career."))
      .finally(() => setLoading(false));
  }, [id]);

  if (loading) return <Loading />;
  if (error) return <p className="error">{error}</p>;

  return (
    <section>
      <Link to="/careers">All careers</Link>
      <h1>{career.careerName}</h1>
      {career.careerFieldName && <p className="badge">{career.careerFieldName}</p>}
      <p className="lead">{career.description}</p>

      <h2>Your career pathway</h2>
      <ol className="pathway">
        <li><strong>Your school years</strong> (Grades 9-12): choose subjects that support this career.</li>
        <li><strong>After matric</strong>: explore qualifications related to this career.</li>
        <li><strong>Choose an institution</strong>: look at universities and colleges that offer them.</li>
        <li><strong>Check admission requirements</strong>: compare your marks with the published requirements.</li>
        <li><strong>Explore funding</strong>: <Link to="/bursaries">browse bursaries</Link>.</li>
      </ol>
      <p className="note">
        Illustrative pathway. Always check each institution's current information.
      </p>
    </section>
  );
}
