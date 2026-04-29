import { useEffect, useState } from "react";
import { getLeaderboard } from "../services/api";

function Leaderboard() {
  const [data, setData] = useState([]);

  useEffect(() => {
    getLeaderboard().then(res => setData(res.data));
  }, []);

  return (
    <div className="container mt-5">
      <h2 className="text-center mb-4">Leaderboard</h2>

      <table className="table table-striped table-bordered shadow">
        <thead className="table-dark">
          <tr>
            <th>Rank</th>
            <th>Name</th>
            <th>Score</th>
          </tr>
        </thead>
        <tbody>
          {data.map((u, i) => (
            <tr key={i}>
              <td>{i + 1}</td>
              <td>{u.username}</td>
              <td>{u.score}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default Leaderboard;