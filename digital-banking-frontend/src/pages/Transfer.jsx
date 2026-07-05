import { useState } from "react";
import Layout from "../components/Layout";
import api from "../services/api";
import "../styles/Transfer.css";

function Transfer() {
  const [formData, setFormData] = useState({
    toUserId: "",
    amount: "",
  });

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      const fromUserId =
        localStorage.getItem("userId");

      const response = await api.post(
        "/transfer",
        {
          fromUserId: Number(fromUserId),
          toUserId: Number(
            formData.toUserId
          ),
          amount: Number(
            formData.amount
          ),
        }
      );

      alert(response.data.message);

      setFormData({
        toUserId: "",
        amount: "",
      });
    } catch (error) {
      console.error(error);

      if (error.response) {
        alert(error.response.data);
      } else {
        alert(
          "Transfer Failed"
        );
      }
    }
  };

  return (
    <Layout>
  <div className="transfer-container">
    <h1>Fund Transfer</h1>

    <div className="transfer-card">
      <h3>Transfer Details</h3>

      <form onSubmit={handleSubmit}>
        <label>Receiver User ID</label>

        <input
          type="number"
          name="toUserId"
          placeholder="Enter Receiver User ID"
          value={formData.toUserId}
          onChange={handleChange}
          required
        />

        <label>Amount</label>

        <input
          type="number"
          name="amount"
          placeholder="Enter Amount"
          value={formData.amount}
          onChange={handleChange}
          required
        />

        <button type="submit">
          Transfer Funds
        </button>
      </form>
    </div>
  </div>
</Layout>
  );
}

export default Transfer;