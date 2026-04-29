import { useNavigate } from "react-router-dom";

function Result({ result }) {
  const navigate = useNavigate();

  return (
    <div className="container text-center mt-5">
      <div className="card p-4 shadow mx-auto" style={{ maxWidth: "400px" }}>
        <h2 className="mb-3">Your Result</h2>

        <p className="fs-5">Score: <b>{result?.score}</b></p>
        <p className="fs-5">Percentage: <b>{result?.percentage}%</b></p>

        <button
          className="btn btn-info w-100 mt-3"
          onClick={() => navigate("/leaderboard")}
        >
          View Leaderboard
        </button>
      </div>
    </div>
  );
}

export default Result;