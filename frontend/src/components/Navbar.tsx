import { Link, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

function Navbar() {
  const { logoutUser } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logoutUser();
    navigate("/login");
  };

  return (
    <nav className="bg-white shadow px-6 py-4 flex items-center justify-between">
      <h1 className="text-xl font-bold text-slate-800">Task Habit Tracker</h1>

      <div className="flex gap-4 items-center">
        <Link to="/dashboard" className="text-slate-700 hover:text-black">
          Dashboard
        </Link>
        <Link to="/tasks" className="text-slate-700 hover:text-black">
          Tasks
        </Link>
        <Link to="/habits" className="text-slate-700 hover:text-black">
          Habits
        </Link>
        <button
          onClick={handleLogout}
          className="bg-red-500 text-white px-4 py-2 rounded-lg hover:bg-red-600"
        >
          Logout
        </button>
      </div>
    </nav>
  );
}

export default Navbar;