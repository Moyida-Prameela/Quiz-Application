import axios from "axios";

const api = axios.create({
  baseURL: "http://localhost:8080/quizapp"
});

export const getQuestions = () => api.get("/questions");

export const submitQuiz = (data) => api.post("/quiz/submit", data);

export const getLeaderboard = () => api.get("/leaderboard");