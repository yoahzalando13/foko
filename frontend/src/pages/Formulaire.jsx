import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { formUser, getCurrentUser } from "../services/authServices";

export default function Formulaire() {
  const [nomUser, setNomUser] = useState("");
  const [prenomUser, setPrenomUser] = useState("");
  const [ageUser, setAgeUser] = useState("");
  const [loading, setLoading] = useState(true);

  const navigate = useNavigate();

  useEffect(() => {
    async function checkUserProfile() {
      try {
        const user = await getCurrentUser();

        console.log("Utilisateur connecté :", user);

        // Si le user a déjà rempli le formulaire
        if (
          user &&
          user.nomUser &&
          user.prenomUser &&
          user.ageUser
        ) {
          navigate("/accueil", { replace: true });
          return;
        }

        // Sinon on affiche le formulaire
        setLoading(false);
      } catch (error) {
        console.log("Profil non trouvé, affichage du formulaire");
        setLoading(false);
      }
    }

    checkUserProfile();
  }, [navigate]);

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      await formUser({
        nomUser,
        prenomUser,
        ageUser: Number(ageUser),
      });

      navigate("/accueil", { replace: true });
    } catch (error) {
      console.error("Form submission failed:", error);
    }
  };

  if (loading) {
    return <p>Vérification du profil...</p>;
  }

  return (
    <div>
      <h1>Formulaire d'inscription</h1>

      <form onSubmit={handleSubmit}>
        <label htmlFor="nomUser">NomUser :</label>
        <input
          type="text"
          id="nomUser"
          name="nomUser"
          value={nomUser}
          onChange={(e) => setNomUser(e.target.value)}
        />

        <label htmlFor="prenomUser">PrenomUser :</label>
        <input
          type="text"
          id="prenomUser"
          name="prenomUser"
          value={prenomUser}
          onChange={(e) => setPrenomUser(e.target.value)}
        />

        <label htmlFor="ageUser">AgeUser :</label>
        <input
          type="number"
          id="ageUser"
          name="ageUser"
          value={ageUser}
          onChange={(e) => setAgeUser(e.target.value)}
        />

        <button type="submit">Confirmer</button>
      </form>
    </div>
  );
}