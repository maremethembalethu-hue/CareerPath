
// In development "/api" is forwarded to http://localhost:8080 (see vite.config.js).
const API_URL = import.meta.env.VITE_API_URL || "/api";

async function get(path) {
  const response = await fetch(`${API_URL}${path}`);
  if (!response.ok) {
    throw new Error(`Request failed (${response.status})`);
  }
  return response.json();
}

export const getCareers = () => get("/careers");
export const getCareerById = (id) => get(`/careers/${id}`);
export const getBursaries = () => get("/bursaries");
