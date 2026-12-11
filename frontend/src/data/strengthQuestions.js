export const STRENGTH_QUESTIONS = [
  {
    id: "teamwork",
    text: "When you work on a project, what do you prefer?",
    options: [
      { id: "team", label: "Working with a team", categories: ["teamwork", "social"] },
      { id: "alone", label: "Working on my own", categories: ["research", "problem-solving"] },
      { id: "lead", label: "Leading and organising others", categories: ["business", "communication"] },
    ],
  },
  {
    id: "fun",
    text: "Which sounds the most fun?",
    options: [
      { id: "fix", label: "Fixing something that is broken", categories: ["practical", "problem-solving", "engineering"] },
      { id: "story", label: "Writing or telling a story", categories: ["language", "creativity"] },
      { id: "help", label: "Helping someone who feels sad or sick", categories: ["care", "social", "support"] },
      { id: "why", label: "Finding out why something happens", categories: ["science", "research"] },
    ],
  },
  {
    id: "learning",
    text: "How do you like to learn?",
    options: [
      { id: "hands", label: "By doing it with my hands", categories: ["practical", "physical"] },
      { id: "read", label: "By reading and researching", categories: ["research", "language"] },
      { id: "talk", label: "By talking and discussing", categories: ["communication", "social"] },
      { id: "draw", label: "By watching, drawing and designing", categories: ["design", "creativity"] },
    ],
  },
  {
    id: "place",
    text: "Where would you like to work one day?",
    options: [
      { id: "outdoors", label: "Outdoors", categories: ["nature", "physical", "animals"] },
      { id: "office", label: "In an office", categories: ["business", "numbers", "technology"] },
      { id: "lab", label: "In a lab or workshop", categories: ["science", "engineering"] },
      { id: "people", label: "With people all day", categories: ["social", "care", "communication"] },
    ],
  },
];
