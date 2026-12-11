import { useEffect, useState } from "react";
import { getBursaries } from "../services/api.js";
import Loading from "../components/Loading.jsx";

export default function BursariesPage() {
  const [bursaries, setBursaries] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    getBursaries()
      .then(setBursaries)
      .catch(() => setError("We could not load bursaries right now."))
      .finally(() => setLoading(false));
  }, []);

  if (loading) return <Loading />;
  if (error) return <p className="error">{error}</p>;

  return (
    <section>
      <h1>Bursaries and opportunities</h1>
      {bursaries.length === 0 && <p>No bursaries listed yet.</p>}
      {bursaries.map((b) => (
        <div key={b.id} className="card">
          <h3>{b.bursaryName}</h3>
          {b.sourceSite && <p className="note">Source: {b.sourceSite}</p>}
          <div className="actions">
            {b.officialApplicationUrl && (
              <a className="btn btn-primary" href={b.officialApplicationUrl} target="_blank" rel="noreferrer">
                Apply
              </a>
            )}
            {b.listingUrl && (
              <a className="btn btn-secondary" href={b.listingUrl} target="_blank" rel="noreferrer">
                More info
              </a>
            )}
          </div>
        </div>
      ))}
    </section>
  );
}
