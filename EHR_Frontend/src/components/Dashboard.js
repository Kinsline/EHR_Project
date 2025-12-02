import { getUserRole, logout } from "../utils/auth";
import { useNavigate } from "react-router-dom";

export default function Dashboard() {
  const navigate = useNavigate();
  const role = getUserRole();

  const handleLogout = () => {
    logout();
    navigate("/login");
  };

  return (
    <div className="p-6">
      <h1 className="text-2xl mb-4">Dashboard ({role})</h1>
      <button onClick={handleLogout} className="bg-red-600 text-white p-2 rounded">Logout</button>
    </div>
  );
}
