import { Routes, Route } from "react-router-dom";
import Navbar from "./components/Navbar.jsx";
import HomePage from "./pages/HomePage.jsx";
import InterestPage from "./pages/InterestPage.jsx";
import StrengthsPage from "./pages/StrengthsPage.jsx";
import RecommendationsPage from "./pages/RecommendationsPage.jsx";
import CareerDetailsPage from "./pages/CareerDetailsPage.jsx";
import { ListPage, DetailPage } from "./pages/Directory.jsx";

export default function App() {
  return (
    <>
      <Navbar />
      <main className="container">
        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/interests" element={<InterestPage />} />
          <Route path="/strengths" element={<StrengthsPage />} />
          <Route path="/recommendations" element={<RecommendationsPage />} />
          <Route path="/careers/:id" element={<CareerDetailsPage />} />
          {["careers", "institutions", "qualifications", "bursaries"].map((t) => (
            <Route key={t} path={`/${t}`} element={<ListPage key={t} type={t} />} />
          ))}
          {["institutions", "qualifications", "bursaries"].map((t) => (
            <Route key={t} path={`/${t}/:id`} element={<DetailPage key={t} type={t} />} />
          ))}
        </Routes>
      </main>
    </>
  );
}
