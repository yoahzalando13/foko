import {useState} from "react";
import { useNavigate } from "react-router-dom";
import { getUserDetails } from "../services/authServices"; 

export default function FormulaireDetail() {
    const [couleurPreferer, setCouleurPreferer] = useState("");
    const [couleurPeau, setCouleurPeau] = useState("");
    const [taille, setTaille] = useState("");
    const [poids, setPoids] = useState("");
    const [morphologie, setMorphologie] = useState("");
    const [genre, setGenre] = useState("");
    const navigate = useNavigate();

    const handlesubmit = async () => {
        try {
            const response = await getUserDetails({couleurPreferer, couleurPeau, taille, poids, morphologie, genre});
            navigate("/profile");
        } catch (error) {
            console.error("Error fetching user details:", error);
        }
    };

  return (
    <div>
      <h1>Formulaire Detail</h1>
      <form onSubmit={handlesubmit}>
        <label htmlFor="couleurPreferer">Couleur Préférée:</label>
        <input 
            type="color" 
            id="couleurPreferer" 
            name="couleurPreferer" 
            value={couleurPreferer} 
            onChange={(e) => setCouleurPreferer(e.target.value)} />
        <label htmlFor="couleurPeau">Couleur de la Peau:</label>
        <input 
            type="text" 
            id="couleurPeau" 
            name="couleurPeau" 
            value={couleurPeau} 
            onChange={(e) => setCouleurPeau(e.target.value)} />
        <label htmlFor="taille">Taille en cm:</label>
        <input 
            type="text" 
            id="taille" 
            name="taille" 
            value={taille} 
            onChange={(e) => setTaille(e.target.value)} />
        <label htmlFor="poids">Poids en kg:</label>
        <input 
            type="text" 
            id="poids" 
            name="poids" 
            value={poids} 
            onChange={(e) => setPoids(e.target.value)} />
        <label htmlFor="morphologie">Morphologie:</label>
        <input 
            type="text" 
            id="morphologie" 
            name="morphologie" 
            value={morphologie} 
            onChange={(e) => setMorphologie(e.target.value)} />
        
        <label htmlFor="genre">Genre:</label>
        <select 
            name="genre" 
            id="genre" 
            value={genre} 
            onChange={(e) => setGenre(e.target.value)}>
                <option value="">Sélectionnez un genre</option>
                <option value="masculin">Masculin</option>
                <option value="féminin">Féminin</option>
        </select>
        <button type="submit">Soumettre</button>
      </form>
    </div>
  );
}