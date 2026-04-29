import { BrowserRouter, Routes, Route } from "react-router-dom";
import Home from "./components/Home";
import Quiz from "./components/Quiz";
import Result from "./components/Result";
import Leaderboard from "./components/Leaderboard";
import Navbar from "./components/Navbar";
import ProtectedRoute from "./components/ProtectedRoute";

import { useState} from "react";

function App() {
 const [username, setUsername] = useState(
  localStorage.getItem("username") || ""
);
  const [result, setResult] = useState(null);

  

  return (
    <BrowserRouter>
      
      {/* 🔥 Navbar always visible */}
      <Navbar username={username} setUsername={setUsername} />

      <Routes>

        {/* 🟢 Public Route */}
        <Route
          path="/"
          element={<Home setUsername={setUsername} />}
        />

        {/* 🔒 Protected Quiz Route */}
        <Route
          path="/quiz"
          element={
            <ProtectedRoute username={username}>
              <Quiz username={username} setResult={setResult} />
            </ProtectedRoute>
          }
        />

        {/* 🔒 Protected Result Route */}
        <Route
          path="/result"
          element={
            <ProtectedRoute username={username}>
              <Result result={result} />
            </ProtectedRoute>
          }
        />

        {/* 🟢 Public Leaderboard */}
        <Route
          path="/leaderboard"
          element={<Leaderboard />}
        />

      </Routes>
    </BrowserRouter>
  );
}

export default App;