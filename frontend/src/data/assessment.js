// riasec letters: R Realistic, I Investigative, A Artistic, S Social, E Enterprising, C Conventional
const o = (id, label, ...riasec) => ({ id, label, riasec });
export const QUESTIONS = [
  { id: "interests", title: "What do you enjoy doing?", help: "Choose all that apply.", multi: true, required: true, options: [
    o("build", "Building or repairing things", "R"), o("puzzle", "Solving puzzles and maths problems", "I"),
    o("create", "Creating art, designs or videos", "A"), o("help", "Helping or teaching other people", "S"),
    o("lead", "Leading a group or starting a business", "E"), o("organise", "Organising information and numbers", "C")] },
  { id: "strengths", title: "What are you good at?", help: "Choose what sounds like you. This is about how you see yourself, not a test.", multi: true, required: true, options: [
    o("maths", "Solving maths problems", "I", "C"), o("tech", "Understanding how technology works", "I", "R"),
    o("talk", "Talking with people", "S", "E"), o("explain", "Explaining hard ideas", "S"),
    o("ideas", "Finding creative solutions", "A"), o("tools", "Working with tools and equipment", "R"),
    o("analyse", "Analysing information", "I", "C"), o("plan", "Planning and organising", "E", "C")] },
  { id: "dislikes", title: "What would you least enjoy?", help: "Optional. These lower a match slightly. They never rule a career out.", multi: true, negative: true, options: [
    o("numbers", "Working with numbers for a long time", "C"), o("speaking", "Speaking to big groups", "E", "S"),
    o("machines", "Working with machinery", "R"), o("outside", "Working outdoors", "R"),
    o("alone", "Working alone for long periods", "I"), o("admin", "Repetitive office tasks", "C"),
    o("compete", "A very competitive workplace", "E")] },
  { id: "place", title: "Which workplace sounds best?", help: "Pick one.", required: true, options: [
    o("office", "An office with computers", "I", "C"), o("hospital", "A hospital or clinic", "S"),
    o("lab", "A laboratory", "I"), o("site", "A workshop or building site", "R"),
    o("class", "A classroom", "S"), o("business", "A busy business", "E"), o("nature", "Outdoors with nature", "R")] },
  { id: "problems", title: "Which problems would you like to solve?", help: "Choose all that apply.", multi: true, required: true, options: [
    o("tech", "Make technology that helps people", "I", "A"), o("disease", "Find treatments for disease", "I", "S"),
    o("roads", "Build roads, bridges and homes", "R"), o("school", "Help children learn", "S"),
    o("env", "Protect the environment", "R", "I"), o("money", "Manage businesses and money", "E", "C")] },
];
