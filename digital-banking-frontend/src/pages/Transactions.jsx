import { useEffect, useState } from "react";
import Layout from "../components/Layout";
import axios from "axios";
import "../styles/Transactions.css";

function Transactions() {
  const [transactions, setTransactions] = useState([]);

  useEffect(() => {
    loadTransactions();
  }, []);

  const loadTransactions = async () => {
    try {
      const userId = localStorage.getItem("userId");

      const response = await axios.get(
        `http://localhost:8080/api/transactions/${userId}`
      );

      setTransactions(response.data);
    } catch (error) {
      console.error(error);
      alert("Failed to load transactions");
    }
  };

  return (
    <Layout>
      <h1>Transaction History</h1>

      <table className="transaction-table">
        <thead>
          <tr>
            <th>Type</th>
            <th>Amount</th>
            <th>Date</th>
          </tr>
        </thead>

        <tbody>
          {transactions.map((txn, index) => (
            <tr key={index}>
              <td>
  <span
    className={
      txn.transactionType.includes("RECEIVED") ||
      txn.transactionType === "DEPOSIT"
        ? "credit-badge"
        : "debit-badge"
    }
  >
    {txn.transactionType}
  </span>
</td>

              <td>₹{txn.amount}</td>

              <td>
                {new Date(
                  txn.transactionDate
                ).toLocaleString()}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </Layout>
  );
}

export default Transactions;