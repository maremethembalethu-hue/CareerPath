import { useEffect, useState } from "react";
import { Link, useParams } from "react-router-dom";
import { careersApi, institutionsApi, qualificationsApi, bursariesApi } from "../services/api.js";
import Loading from "../components/Loading.jsx";

const TYPES = {
  careers: { api: careersApi, title: "Explore careers", name: "careerName" },
  institutions: { api: institutionsApi, title: "Where to study", name: "institutionName" },
  qualifications: { api: qualificationsApi, title: "Courses and qualifications", name: "qualificationTitle" },
  bursaries: { api: bursariesApi, title: "Bursaries", name: "bursaryName" },
};
const PAGE = 6;
const nameOf = (item, type) => item[TYPES[type].name] || item.name || item.title || "Unnamed";

function useLoad(load, key) {
  const [state, setState] = useState({ loading: true });
  useEffect(() => {
    let live = true;
    setState({ loading: true });
    load()
      .then((data) => live && setState({ data }))
      .catch(() => live && setState({ error: true }));
    return () => { live = false; };
  }, [key]);
  return state;
}
const Failed = () => <p className="error">This didn't load. Check your connection and refresh the page.</p>;

export function ListPage({ type }) {
  const { data, loading, error } = useLoad(TYPES[type].api.all, type);
  const [query, setQuery] = useState("");
  const [count, setCount] = useState(PAGE);
  if (loading) return <Loading />;
  if (error) return <Failed />;
  const found = data.filter((i) => nameOf(i, type).toLowerCase().includes(query.toLowerCase()));

  return (
    <section>
      <h1>{TYPES[type].title}</h1>
      <label className="field">Search by name
        <input type="search" value={query} onChange={(e) => { setQuery(e.target.value); setCount(PAGE); }} />
      </label>
      {found.slice(0, count).map((item) => (
        <Link key={item.id} to={`/${type}/${item.id}`} className="card row">
          <h3>{nameOf(item, type)}</h3>
          <span aria-hidden="true">›</span>
        </Link>
      ))}
      {count < found.length
        ? <button className="btn btn-secondary" onClick={() => setCount(count + PAGE)}>Show more</button>
        : <p className="note">{found.length ? `That's all ${found.length}.` : "Nothing found. Try a shorter word."}</p>}
    </section>
  );
}

const label = (key) => key.replace(/([A-Z])/g, " $1").replace(/^./, (c) => c.toUpperCase()).replace(/ Url$/, " link");
const text = (v) => Array.isArray(v) ? v.map(text).join(", ")
  : v && typeof v === "object" ? v.name || Object.values(v).filter((x) => typeof x !== "object").join(", ")
  : String(v);

export function DetailPage({ type }) {
  const { id } = useParams();
  const { data, loading, error } = useLoad(() => TYPES[type].api.byId(id), `${type}/${id}`);
  if (loading) return <Loading />;
  if (error) return <Failed />;
  return (
    <section>
      <Link to={`/${type}`}>Back to the list</Link>
      <h1>{nameOf(data, type)}</h1>
      <dl className="card">
        {Object.entries(data)
          .filter(([k, v]) => !["id", "name", TYPES[type].name].includes(k) && !/Id$/.test(k) && v !== null && v !== "")
          .map(([k, v]) => (
            <div key={k}>
              <dt>{label(k)}</dt>
              <dd>{/^https?:\/\//.test(v)
                ? <a href={v} target="_blank" rel="noreferrer">Open official page</a>
                : text(v)}</dd>
            </div>
          ))}
      </dl>
      <p className="note">Always confirm dates and requirements on the official website.</p>
    </section>
  );
}
