// In development "/api" is forwarded to http://localhost:8080 (see vite.config.js).
const API_URL = import.meta.env.VITE_API_URL || "/api";

async function request(path, method = "GET", body) {
  const res = await fetch(`${API_URL}${path}`, body && {
    method, headers: { "Content-Type": "application/json" }, body: JSON.stringify(body),
  });
  if (!res.ok) throw new Error(`Request failed (${res.status})`);
  return res.json();
}
const resource = (path) => ({
  all: () => request(path),
  byId: (id) => request(`${path}/${encodeURIComponent(id)}`),
  create: (dto) => request(path, "POST", dto),
});
// Every controller has GET, GET /{id}, POST and PUT /{id}.
const updatable = (path) => ({ ...resource(path), update: (id, dto) => request(`${path}/${id}`, "PUT", dto) });

export const careersApi = updatable("/careers");
export const institutionsApi = updatable("/institutions");
export const qualificationsApi = updatable("/qualifications");
export const bursariesApi = updatable("/bursaries");

export const getCareers = careersApi.all;
export const getCareerById = careersApi.byId;

// Suggested subjects (Grades 10-12) and bursaries for one career's field.
export const getCareerPathway = (id) => request(`/careers/${encodeURIComponent(id)}/pathway`);
