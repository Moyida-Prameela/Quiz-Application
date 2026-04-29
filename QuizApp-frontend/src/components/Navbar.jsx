import { Link, useNavigate } from "react-router-dom";

function Navbar({ username, setUsername }) {
  const navigate = useNavigate();

  const handleLogout = () => {
    setUsername("");              // clear username
    localStorage.removeItem("username"); // optional
    navigate("/");                // go to home
  };

  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-dark">
      <div className="container">

        <Link className="navbar-brand" to="/">
          <i className="bi bi-lightbulb-fill me-2"></i>
          Quiz App
        </Link>

        <div className="collapse navbar-collapse">
          <ul className="navbar-nav ms-auto align-items-center">

            <li className="nav-item">
              <Link className="nav-link" to="/">
                <i className="bi bi-house-fill me-1"></i> Home
              </Link>
            </li>

            <li className="nav-item">
              <Link className="nav-link" to="/quiz">
                <i className="bi bi-pencil-square me-1"></i> Quiz
              </Link>
            </li>

            <li className="nav-item">
              <Link className="nav-link" to="/leaderboard">
                <i className="bi bi-trophy-fill me-1"></i> Leaderboard
              </Link>
            </li>

            {/* 👤 Username */}
            {username && (
              <>
                <li className="nav-item ms-3">
                  <span className="navbar-text text-warning">
                    <i className="bi bi-person-circle me-1"></i>
                    {username}
                  </span>
                </li>

                {/* 🔥 Logout Button */}
                <li className="nav-item ms-2">
                  <button
                    className="btn btn-danger btn-sm"
                    onClick={handleLogout}
                  >
                    <i className="bi bi-box-arrow-right me-1"></i>
                    Logout
                  </button>
                </li>
              </>
            )}

          </ul>
        </div>

      </div>
    </nav>
  );
}

export default Navbar;