# CareerPath Web application

CareerPath SA is a free, privacy-first, mobile-friendly web application designed to help South African learners in Grades 9 to 12 make informed decisions about their education and future careers.

![The learner journey](docs/image/learner-journey.svg)

---

## Screenshots

<table>
  <tr>
    <th>Home</th>
    <th>Career quiz</th>
  </tr>
  <tr>
    <td><img src="docs/screenshots/home-desktop.png" width="450"></td>
    <td><img src="docs/screenshots/discover.png" width="450"></td>
  </tr>
  <tr>
    <th>Career page</th>
    <th>Recommendations</th>
  </tr>
  <tr>
    <td><img src="docs/screenshots/career-pathway.png" width="450"></td>
    <td><img src="docs/screenshots/results.png" width="450"></td>
  </tr>
  <tr>
    <th colspan="2">Lessons</th>
  </tr>
  <tr>
    <td colspan="2" align="center">
      <img src="docs/screenshots/lesson.png" width="600">
    </td>
  </tr>
</table>

## What it does

- **Learn:** short lessons on choosing Grade 10 subjects, the APS, interest types and bursaries, each with a self-check. Progress is saved only in the learner's own browser.
- **Discover:** a five-step quiz based on the RIASEC interest model (interests, strengths, dislikes, workplace, problems to solve). It suggests careers to explore and explains why.
- **Career pages:** for each career, the suggested subjects for Grades 10 to 12 and the bursaries listed for that career's field.
- **Directories:** search careers, institutions, qualifications and bursaries.
- **Low data:** no external fonts or images, works on a small phone screen.


## How it works

![Architecture](docs/image/architecture.svg)

1. The React website talks to a Spring Boot REST API through Nginx (`/api/*`).
2. The API reads public data from PostgreSQL. It stores nothing about learners.
3. At start-up the API imports the CSV files in `backend/data/csv`. A table that already has data is skipped, so restarts are safe.
4. The quiz is scored in the browser, so learner answers never leave the device.

The database also holds institutions, qualifications, admission requirements and application periods.


## Tech stack

| Part | Technology |
|---|---|
| Website | React, Vite, Tailwind CSS, React Router |
| API | Java 21, Spring Boot 4, Spring Data JPA, ModelMapper |
| Database | PostgreSQL 16 |
| Run | Docker Compose, Nginx |


## Project structure

```
careerpath/
- frontend/            React website (src/pages, src/components, src/data, src/recommendation)
- backend/
   - data/csv/        Source data imported at start-up
   - src/main/java/com/careerpath/demp/
       - controllers/ REST endpoints
       - services/    Business logic
       - repositories/
       - imports/     CSV importer
- docs/                Diagrams and screenshots
- docker-compose.yml
```

## Run it

```bash
docker compose up -d --build
```

The backend must see the CSV files. 

**Frontend only (development):**

```bash
cd frontend
npm install
npm run dev
```

## API

| Method | Path | Purpose |
|---|---|---|
| GET, POST | `/careers`, `/institutions`, `/qualifications`, `/bursaries` | List or create |
| GET, PUT | `/{resource}/{id}` | Read or update one record |
| GET | `/careers/{id}/pathway` | Suggested subjects and bursaries for a career |

`/careers/{id}/pathway` returns the career, its suggested subjects, up to 12 bursaries for its field and the total number found.

## Class diagram

![CareerPath: Class diagram](docs/image/class_diagram.png)

## Known limitations

- Subject suggestions come from one source column per career, not from each institution's requirements.
- Bursaries are matched to a career by field category. Many entries are directory listings marked as pending verification.
- Some career fields (for example trades, transport, hospitality) have no matching bursary category yet.
- The quiz has not been tested with learners or career counsellors.

## Declaration of Generative AI Use

**Generative AI** tools were used to assist with the design and development of the frontend of the CareerPath SA application. AI assistance was used to explore frontend design ideas, improve the user interface and layout, and provide guidance on navigation, styling, and user interactions. AI was also used as a support tool to explain understanding.

All AI-generated suggestions and code were reviewed, adapted, and integrated into the project. The final implementation, testing, and decisions regarding the frontend were undertaken by **the project developer**.
