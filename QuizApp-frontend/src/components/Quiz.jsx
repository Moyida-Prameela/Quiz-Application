import { useEffect, useState, useRef } from "react";
import { getQuestions, submitQuiz } from "../services/api";
import { useNavigate } from "react-router-dom";

function Quiz({ username, setResult }) {
  const [questions, setQuestions] = useState([]);
  const [answers, setAnswers] = useState([]);
  const [timeLeft, setTimeLeft] = useState(60);
  const [submitted, setSubmitted] = useState(false);

  const hasSubmitted = useRef(false); // 🔥 prevents multiple auto submits

  const navigate = useNavigate();

  // 🔹 Fetch questions
  useEffect(() => {
    getQuestions().then(res => setQuestions(res.data));
  }, []);

  // 🔹 Submit quiz
  const handleSubmit = async () => {
    if (hasSubmitted.current) return;

    hasSubmitted.current = true;
    setSubmitted(true);

    const res = await submitQuiz({ username, answers });
    setResult(res.data);
    navigate("/result");
  };

  // 🔹 Timer logic (FIXED ✅)
  useEffect(() => {
    if (timeLeft <= 0) {
      handleSubmit();
      return;
    }

    const timer = setTimeout(() => {
      setTimeLeft(prev => prev - 1); // ✅ safe update
    }, 1000);

    return () => clearTimeout(timer);
  }, [timeLeft]);

  // 🔹 Select answer
  const handleSelect = (qid, ans) => {
    setAnswers(prev => {
      const filtered = prev.filter(a => a.questionId !== qid);
      return [...filtered, { questionId: qid, answer: ans }];
    });
  };

  // 🔹 Get selected answer
  const getSelectedAnswer = (qid) => {
    const found = answers.find(a => a.questionId === qid);
    return found ? found.answer : null;
  };

  return (
    <div className="container mt-4">

      {/* 🔥 Timer */}
      <h4 className={`text-center ${timeLeft < 10 ? "text-danger" : "text-success"}`}>
        Time Left: {timeLeft}s
      </h4>

      {/* 🔥 Progress Bar */}
      <div className="progress mb-3">
        <div
          className="progress-bar bg-danger"
          style={{ width: `${(timeLeft / 60) * 100}%` }}
        ></div>
      </div>

      {/* 🔥 Warning */}
      {timeLeft <= 10 && (
        <p className="text-danger text-center">⚠ Hurry up! Time is running out</p>
      )}

      <h3 className="text-center mb-4">Welcome {username}</h3>

      {/* 🔹 Questions */}
      {questions.map((q, index) => (
        <div key={q.id} className="card mb-3 shadow-sm p-3">
          <h5>{index + 1}. {q.question}</h5>

          <div className="mt-2">
            {["A", "B", "C", "D"].map(opt => {
              const selected = getSelectedAnswer(q.id) === opt;

              return (
                <button
                  key={opt}
                  className={`btn m-1 ${
                    selected ? "btn-success" : "btn-outline-primary"
                  }`}
                  onClick={() => handleSelect(q.id, opt)}
                  disabled={submitted} // 🔥 disable after submit
                >
                  {q["option" + opt]}
                </button>
              );
            })}
          </div>
        </div>
      ))}

      {/* 🔹 Submit Button */}
      <div className="text-center">
        <button
          className="btn btn-success px-4"
          onClick={handleSubmit}
          disabled={submitted}
        >
          Submit Quiz
        </button>
      </div>

    </div>
  );
}

export default Quiz;