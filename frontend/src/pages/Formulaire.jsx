import {useState} from "react";
import { useNavigate } from "react-router-dom";
import { formUser } from "../services/authServices";  


export default function Formulaire() {
  const [nomUser, setNomUser] = useState("");
  const [prenomUser, setPrenomUser] = useState("");
  const [ageUser, setAgeUser] = useState("");

  const navigate = useNavigate();
    


  const handleSubmit = async () => {
      try {
        const response = await formUser({ nomUser, prenomUser, ageUser });
        console.log("Form submission successful:", response);
        navigate("/formulairedetail");
      } catch (error) {
        console.error("Form submission failed:", error);
      }
  };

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
            onChange={(e) => setNomUser(e.target.value)} />
        <label htmlFor="prenomUser">prenomUser :</label>
        <input 
            type="text" 
            id="prenomUser" 
            name="prenomUser" 
            value={prenomUser}
            onChange={(e) => setPrenomUser(e.target.value)} />
        <label htmlFor="ageUser">AgeUser :</label>
        <input 
            type="number" 
            id="ageUser" 
            name="ageUser" 
            value={ageUser}
            onChange={(e) => setAgeUser(e.target.value)} />
        <button type="submit">Confirmer</button>
      </form>
      <button onClick={() => navigate("/formulairedetail")}>Voir les détails</button>
    </div>
  );
}