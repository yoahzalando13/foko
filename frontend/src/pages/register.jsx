import { useState } from "react";
import { registerUser } from "../services/authServices";

export default function Register() {
  const [numeroUser, setNumeroUser] = useState("");
  const [password, setPassword] = useState("");

  const [loading, setLoading] = useState(false);
  const [success, setSuccess] = useState(false);

  const handleSubmit = async () => {
    setLoading(true);
    setSuccess(false);

    try {
      await registerUser({ numeroUser, password });

      // ⏳ attendre 5 secondes
      setTimeout(() => {
        setLoading(false);
        setSuccess(true);
      }, 5000);

    } catch (error) {
      console.error(error);
      setLoading(false);
    }
  };

  return (
    <div>
      <h1>Register</h1>

      <input
        placeholder="numeroUser"
        value={numeroUser}
        onChange={(e) => setNumeroUser(e.target.value)}
      />

      <input
        placeholder="password"
        type="password"
        value={password}
        onChange={(e) => setPassword(e.target.value)}
      />

      <button onClick={handleSubmit} disabled={loading}>
        {loading ? "Chargement..." : "S'inscrire"}
      </button>

      {success && (
        <p style={{ color: "green" }}>
          ✅ Compte créé avec succès !
        </p>
      )}
    </div>
  );
}