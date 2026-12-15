import { Routes, Route } from "react-router-dom";
import Layout from "./components/Layout.jsx";
import HomePage from "./pages/HomePage.jsx";
import DiscoverPage from "./pages/DiscoverPage.jsx";
import RecommendationsPage from "./pages/RecommendationsPage.jsx";
import CareerDetailsPage from "./pages/CareerDetailsPage.jsx";
import { LearnHub, Lesson } from "./pages/LearnPage.jsx";
import AboutPage from "./pages/AboutPage.jsx";
import { ListPage, DetailPage } from "./pages/Directory.jsx";

export default function App() {
  return (
    <Routes>
      <Route element={<Layout wide />}>
        <Route path="/" element={<HomePage />} />
      </Route>
      <Route element={<Layout />}>
        <Route path="/learn" element={<LearnHub />} />
        <Route path="/learn/:id" element={<Lesson />} />
        <Route path="/discover" element={<DiscoverPage />} />
        <Route path="/recommendations" element={<RecommendationsPage />} />
        <Route path="/about" element={<AboutPage />} />
        <Route path="/careers/:id" element={<CareerDetailsPage />} />
        {["careers", "institutions", "qualifications", "bursaries"].map((t) => (
          <Route key={t} path={`/${t}`} element={<ListPage key={t} type={t} />} />
        ))}
        {["institutions", "qualifications", "bursaries"].map((t) => (
          <Route key={t} path={`/${t}/:id`} element={<DetailPage key={t} type={t} />} />
        ))}
      </Route>
    </Routes>
  );
}
