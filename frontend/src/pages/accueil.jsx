import { useEffect, useState } from "react";
import { getRecommendedUsers } from "../services/authServices";
import { saveAgePreference } from "../services/PreferenceServices";
import { sendCoupleRequest } from "../services/CoupleRequestServices";
import { useNavigate } from "react-router-dom";


export default function Accueil() {
  const [users, setUsers] = useState([]);
  const [agePreference, setAgePreference] = useState("");
  const [message, setMessage] = useState("");
  const [erreur, setErreur] = useState("");

    const Navigate = useNavigate();
    
    const handleSendCoupleRequest = async (receiverId) => {
  try {
    await sendCoupleRequest(receiverId);
    alert("Demande envoyée avec succès");
  } catch (error) {
    console.error(error);
    alert(error.message);
  }
};


  async function loadRecommendedUsers() {
    try {
      const data = await getRecommendedUsers();
      console.log("DATA REÇUE :", data);
      setUsers(data);
    } catch (error) {
      console.error(error);
      setErreur("Impossible de charger les recommandations");
    }
  }

  useEffect(() => {
    loadRecommendedUsers();
  }, []);

  const handlePreferenceSubmit = async (e) => {
    e.preventDefault();

    try {
      await saveAgePreference(agePreference);
      setMessage("Préférence enregistrée avec succès");
      setErreur("");

      await loadRecommendedUsers();
    } catch (error) {
      console.error(error);
      setErreur("Impossible d'enregistrer la préférence");
      setMessage("");
    }
  };

  return (
    <div>
      <h1>Accueil</h1>
        <button type="button" onClick={() => Navigate("/demande")}>
  Voir les demandes
</button>
      <h2>Votre préférence</h2>

      <form onSubmit={handlePreferenceSubmit}>
        <label htmlFor="agePreference">Âge préféré :</label>
        <input
          type="number"
          id="agePreference"
          value={agePreference}
          onChange={(e) => setAgePreference(e.target.value)}
        />

        <button type="submit">Enregistrer</button>
      </form>

      {message && <p>{message}</p>}
      {erreur && <p>{erreur}</p>}

      <h2>Recommandations</h2>

      {users.length === 0 ? (
        <p>Aucune recommandation pour le moment.</p>
      ) : (
   <ul>
  {users.map((user) => (
    <li key={user.id}>
      <strong>
        {user.prenomUser} {user.nomUser}
      </strong>
      <br />
      Âge : {user.ageUser}
      <br />
      État civil : {user.etatUser}
      <br />

      <button onClick={() => handleSendCoupleRequest(user.id)}>
        Demander en couple
      </button>
    </li>
  ))}
</ul>
      )}
    </div>
  );
}