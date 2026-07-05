import { Link, useNavigate, useLocation } from "react-router-dom";
import {
  FaHome,
  FaExchangeAlt,
  FaHistory,
  FaUser,
  FaSignOutAlt,
  FaUniversity,
} from "react-icons/fa";
function Navbar() {
  const fullName =
    localStorage.getItem("fullName") || "Customer";

  return (
    <div className="navbar">
      <div className="navbar-left">
        <h2>Welcome, {fullName}</h2>
        <p>Digital Banking Portal</p>
      </div>

      <div className="navbar-right">
        <p>{new Date().toLocaleString()}</p>
      </div>
    </div>
  );
}

export default Navbar;