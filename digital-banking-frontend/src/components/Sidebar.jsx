import { Link, useNavigate, useLocation } from "react-router-dom";
import {
  FaHome,
  FaExchangeAlt,
  FaHistory,
  FaUser,
  FaSignOutAlt,
  FaUniversity,
} from "react-icons/fa";

function Sidebar() {
  const navigate = useNavigate();
  const location = useLocation();

  const handleLogout = () => {
    localStorage.clear();
    navigate("/");
  };

  return (
    <aside className="sidebar">
      <div className="logo-section">
        <FaUniversity className="bank-icon" />
        <h2>DigiBank</h2>
      </div>

      <nav>
        <Link
          className={location.pathname === "/dashboard" ? "active" : ""}
          to="/dashboard"
        >
          <FaHome /> Dashboard
        </Link>

        <Link
          className={location.pathname === "/transfer" ? "active" : ""}
          to="/transfer"
        >
          <FaExchangeAlt /> Fund Transfer
        </Link>

        <Link
          className={location.pathname === "/transactions" ? "active" : ""}
          to="/transactions"
        >
          <FaHistory /> Transactions
        </Link>

        <Link
          className={location.pathname === "/profile" ? "active" : ""}
          to="/profile"
        >
          <FaUser /> Profile
        </Link>
      </nav>

      <button className="logout-btn" onClick={handleLogout}>
        <FaSignOutAlt /> Logout
      </button>
    </aside>
  );
}

export default Sidebar;