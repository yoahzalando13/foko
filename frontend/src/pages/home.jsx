import { useNavigate } from "react-router-dom";

export default function Home() {
  const navigate = useNavigate();

  const goToRegister = () => {
    navigate("/register");
  };
  const goToLogin = () => {
    navigate("/login");
  }

  return (
    <div>
      <h1>Home Page</h1>
      <button onClick={goToRegister}>
        inscrire
      </button>
      <button onClick={goToLogin}>
        se connecter
      </button>
    </div>
  );
}