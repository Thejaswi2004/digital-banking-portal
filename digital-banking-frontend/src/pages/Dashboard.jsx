import { useEffect, useState } from "react";
import Layout from "../components/Layout";
import BalanceChart from "../components/BalanceChart";
import api from "../services/api";
import axios from "axios";

function Dashboard() {
  const [accountData, setAccountData] = useState({
    accountNumber: "",
    fullName: "",
    balance: 0,
  });

  const [miniStatement, setMiniStatement] = useState([]);

  useEffect(() => {
    loadBalance();
    loadMiniStatement();
  }, []);

  const loadBalance = async () => {
    try {
      const userId = localStorage.getItem("userId");

      const response = await api.get(
        `/balance/${userId}`
      );

      setAccountData(response.data);
    } catch (error) {
      console.error(error);
    }
  };

  const loadMiniStatement = async () => {
    try {
      const userId = localStorage.getItem("userId");

      const response = await axios.get(
        `http://localhost:8080/api/account/mini-statement/${userId}`
      );

      setMiniStatement(response.data || []);
    } catch (error) {
      console.error(error);
    }
  };

  return (
    <Layout>
      <div className="hero-card">
        <div>
          <p>Available Balance</p>

          <h1>
            ₹
            {Number(
              accountData.balance
            ).toLocaleString()}
          </h1>

          <span>
            A/C No :
            {accountData.accountNumber}
          </span>
        </div>
      </div>

      <div className="cards">
        <div className="card">
          <h3>Account Type</h3>
          <p>Savings</p>
        </div>

        <div className="card">
          <h3>Status</h3>
          <p>Active ✅</p>
        </div>

        <div className="card">
          <h3>Branch</h3>
          <p>Digital Branch</p>
        </div>

        <div className="card">
          <h3>Customer</h3>
          <p>{accountData.fullName}</p>
        </div>
      </div>

      <div className="chart-card">
        <BalanceChart />
      </div>

      <div className="card transactions-card">
        <h3>Recent Transactions</h3>

        <table className="transaction-table">
          <thead>
            <tr>
              <th>Type</th>
              <th>Amount</th>
              <th>Date</th>
            </tr>
          </thead>

          <tbody>
            {miniStatement.length > 0 ? (
              miniStatement.map((txn, index) => (
                <tr key={index}>
                  <td>{txn.transactionType}</td>
                  <td>₹{txn.amount}</td>
                  <td>
                    {new Date(
                      txn.transactionDate
                    ).toLocaleDateString()}
                  </td>
                </tr>
              ))
            ) : (
              <tr>
                <td colSpan="3">
                  No Transactions Available
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>
    </Layout>
  );
}

export default Dashboard;