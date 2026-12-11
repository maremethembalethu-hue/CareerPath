import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

// In development, requests to /api/... are forwarded to Spring Boot on port 8080
// (and "/api" is removed), so the browser never hits a CORS problem.
export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      "/api": {
        target: "http://localhost:8080",
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/api/, ""),
      },
    },
  },
});
