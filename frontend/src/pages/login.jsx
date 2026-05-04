import { useState } from "react";
import { loginUser } from "../services/authServices";
import { useNavigate } from "react-router-dom";

export default function Login() {
  const [numeroUser, setNumeroUser] = useState("");
  const [mdpUser, setMdpUser] = useState("");

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const navigate = useNavigate();

  const handleLogin = async () => {
    setLoading(true);
    setError("");

    try {
      const response = await loginUser({ numeroUser, mdpUser });

      // 🔐 si backend renvoie token
      if (response.token) {
        localStorage.setItem("token", response.token);
      }

      setLoading(false);

      // 🚀 redirection dashboard
      navigate("/formulaire");

    } catch (err) {
      setLoading(false);
      setError("numeroUser ou mot de passe incorrect");
    }
  };

  return (
    <div>
      <h1>Login</h1>

      <input
        placeholder="numeroUser"
        value={numeroUser}
        onChange={(e) => setNumeroUser(e.target.value)}
      />

      <input
        placeholder="Mot de passe"
        type="mdpUser"
        value={mdpUser}
        onChange={(e) => setMdpUser(e.target.value)}
      />

      <button onClick={handleLogin} disabled={loading}>
        {loading ? "Connexion..." : "Se connecter"}
      </button>

      {error && <p style={{ color: "red" }}>{error}</p>}
    </div>
  );
}