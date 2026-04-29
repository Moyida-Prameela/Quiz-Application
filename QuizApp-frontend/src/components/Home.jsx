import { useState } from "react";
import { useNavigate } from "react-router-dom";

function Home({ setUsername }) {
  const [name, setName] = useState("");
  const navigate = useNavigate();

  const startQuiz = () => {
    if (!name) return alert("Enter your name");
    setUsername(name);
    // 🔥 Save in localStorage
    localStorage.setItem("username", name);
    navigate("/quiz");
  };

  return (
    <div className="container text-center mt-5">
      <div className="card p-4 shadow mx-auto" style={{ maxWidth: "400px" }}>
        <h2 className="mb-3">Quiz App</h2>

        <input
          className="form-control mb-3"
          placeholder="Enter your name"
          onChange={(e) => setName(e.target.value)}
        />

        <button className="btn btn-primary w-100" onClick={startQuiz}>
          Start Quiz
        </button>
      </div>
    </div>
  );
}

export default Home;