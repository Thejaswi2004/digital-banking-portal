import axios from "axios";

const api = axios.create({
  baseURL: "http://localhost:8080/api/auth",
});
// axios.get(
  // `http://localhost:8080/api/transactions/${userId}`
// )
export default api;