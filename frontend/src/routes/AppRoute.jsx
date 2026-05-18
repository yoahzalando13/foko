import { Routes, Route } from "react-router-dom";
import Home from "../pages/home";
import Register from "../pages/register";
import Login from "../pages/login";
import Formulaire from "../pages/Formulaire";
import FormulaireDetail from "../pages/formulairedetail";
import Accueil from "../pages/accueil";
import Demande from "../pages/demande";

export default function AppRoute() {
  return (
    <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/register" element={<Register />} />
      <Route path="/login" element={<Login />} />
      <Route path ="/formulaire" element={<Formulaire />} />
      <Route path="/formulairedetail" element={<FormulaireDetail />} />
      <Route path="/accueil" element={<Accueil />} />
      <Route path="/demande" element={<Demande />} />
    </Routes>
  );
}