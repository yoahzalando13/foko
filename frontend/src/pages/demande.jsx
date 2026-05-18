import { useEffect, useState } from "react";
import {
  getReceivedCoupleRequests,
  acceptCoupleRequest,
  refuseCoupleRequest,
} from "../services/CoupleRequestServices";

export default function Demande() {
  const [receivedRequests, setReceivedRequests] = useState([]);
  const [loading, setLoading] = useState(true);
  const [erreur, setErreur] = useState("");
  const [message, setMessage] = useState("");

  async function loadReceivedRequests() {
    try {
      setLoading(true);
      const data = await getReceivedCoupleRequests();
      setReceivedRequests(data);
      setErreur("");
    } catch (error) {
      console.error(error);
      setErreur("Impossible de charger les demandes reçues");
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => {
    loadReceivedRequests();
  }, []);

  const handleAcceptRequest = async (requestId) => {
    try {
      await acceptCoupleRequest(requestId);
      setMessage("Demande acceptée");
      setErreur("");

      await loadReceivedRequests();
    } catch (error) {
      console.error(error);
      setErreur(error.message || "Impossible d'accepter la demande");
      setMessage("");
    }
  };

  const handleRefuseRequest = async (requestId) => {
    try {
      await refuseCoupleRequest(requestId);
      setMessage("Demande refusée");
      setErreur("");

      await loadReceivedRequests();
    } catch (error) {
      console.error(error);
      setErreur(error.message || "Impossible de refuser la demande");
      setMessage("");
    }
  };

  if (loading) {
    return <p>Chargement des demandes...</p>;
  }

  return (
    <div>
      <h1>Demandes reçues</h1>

      {message && <p>{message}</p>}
      {erreur && <p>{erreur}</p>}

      {receivedRequests.length === 0 ? (
        <p>Aucune demande reçue.</p>
      ) : (
        <ul>
          {receivedRequests.map((request) => (
            <li key={request.idCoupleRequest}>
              <strong>
                {request.prenomDemandeur} {request.nomDemandeur}
              </strong>

              <br />
              Âge : {request.ageDemandeur}

              <br />
              Statut : {request.statut}

              <br />

              <button
                type="button"
                onClick={() => handleAcceptRequest(request.idCoupleRequest)}
              >
                Accepter
              </button>

              <button
                type="button"
                onClick={() => handleRefuseRequest(request.idCoupleRequest)}
              >
                Refuser
              </button>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}