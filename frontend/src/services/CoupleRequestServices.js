const API_URL = "http://localhost:8080";

function getToken() {
  return localStorage.getItem("token");
}

export async function sendCoupleRequest(receiverId) {
  const token = getToken();

  console.log("receiverId envoyé =", receiverId);
  console.log("token =", token);

  const response = await fetch(`${API_URL}/couple-requests/${receiverId}`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    const errorText = await response.text();
    console.error("Erreur backend :", response.status, errorText);
    throw new Error(errorText || `Erreur serveur : ${response.status}`);
  }

  return await response.json();
}

export async function getReceivedCoupleRequests() {
  const response = await fetch(`${API_URL}/couple-requests/received`, {
    method: "GET",
    headers: {
      Authorization: `Bearer ${getToken()}`,
    },
  });

  if (!response.ok) {
    const errorText = await response.text();
    throw new Error(errorText || "Erreur lors du chargement des demandes reçues");
  }

  return await response.json();
}

export async function acceptCoupleRequest(requestId) {
  const response = await fetch(`${API_URL}/couple-requests/${requestId}/accept`, {
    method: "PUT",
    headers: {
      Authorization: `Bearer ${getToken()}`,
    },
  });

  if (!response.ok) {
    const errorText = await response.text();
    throw new Error(errorText || "Erreur lors de l'acceptation");
  }

  return await response.json();
}

export async function refuseCoupleRequest(requestId) {
  const response = await fetch(`${API_URL}/couple-requests/${requestId}/refuse`, {
    method: "PUT",
    headers: {
      Authorization: `Bearer ${getToken()}`,
    },
  });

  if (!response.ok) {
    const errorText = await response.text();
    throw new Error(errorText || "Erreur lors du refus");
  }

  return await response.json();
}