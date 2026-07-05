import { useEffect, useState } from "react";
import Layout from "../components/Layout";
import api from "../services/api";

function Profile() {
  const [user, setUser] = useState({
    fullName: "",
    accountNumber: "",
    balance: 0,
  });

  useEffect(() => {
    loadProfile();
  }, []);

  const loadProfile = async () => {
    try {
      const userId = localStorage.getItem("userId");

      const response = await api.get(
        `/balance/${userId}`
      );

      setUser(response.data);
    } catch (error) {
      console.error(error);
    }
  };

  return (
    <Layout>
      <div className="profile-card">
        <div className="profile-avatar">
          👤
        </div>

        <h2>{user.fullName}</h2>

        <div className="profile-info">
          <p>
            <strong>Account Number:</strong>
            {user.accountNumber}
          </p>

          <p>
            <strong>Account Type:</strong>
            Savings
          </p>

          <p>
            <strong>Balance:</strong>
            ₹{user.balance}
          </p>

          <p>
            <strong>Status:</strong>
            Active ✅
          </p>
        </div>
      </div>
    </Layout>
  );
}

export default Profile;