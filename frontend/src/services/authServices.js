export async function registerUser(data) {
  const response = await fetch("http://localhost:8080/auth/register", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify({
      numeroUser: data.numeroUser,
      mdpUser: data.password
    })
  });

  return response.json();
}
export async function loginUser(data) {
  const response = await fetch("http://localhost:8080/auth/login", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    }, // Include cookies in the request
    body: JSON.stringify({
      numeroUser: data.numeroUser,
      mdpUser: data.mdpUser
    })
  });

  if (!response.ok) {
    throw new Error("Login failed");
  }

  return response.json();
}


export async function formUser(data) {

  const token = localStorage.getItem("token");
  console.log("Token retrieved from localStorage:", token);
  const response = await fetch("http://localhost:8080/auth/user", {
    method: "POST",
    headers: { 
      "Content-Type": "application/json",
      "Authorization": "Bearer " + token
    },
    body: JSON.stringify({
      nomUser: data.nomUser,
      prenomUser: data.prenomUser,
      ageUser: data.ageUser
    })
  });

  if (!response.ok) {
    throw new Error("Form submission failed");
  }
  return response.json();
}

export async function getUserDetails(data) {
  const token = localStorage.getItem("token");
  console.log("Token retrieved from localStorage:", token);
  const response = await fetch(`http://localhost:8080/auth/user-detail`, {
    method: "POST",
    headers: { 
      "Content-Type": "application/json",
      "Authorization": "Bearer " + token
    },
    body: JSON.stringify({
      couleurPreferer: data.couleurPreferer,
      couleurPeau: data.couleurPeau,
      taille: data.taille,
      poids: data.poids,
      morphologie: data.morphologie,
      genre: data.genre
    })
  });
  if (!response.ok) {
    throw new Error("Failed to fetch user details");
  }
  return response.json();
}

export async function getCurrentUser() {
  const token = localStorage.getItem("token");

  console.log("Token retrieved from localStorage:", token);

  const response = await fetch("http://localhost:8080/auth/me", {
    method: "GET",
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  const data = await response.json();

  console.log(data);

  if (!response.ok) {
    throw new Error(data.message || "Erreur lors de la récupération de l'utilisateur");
  }

  return data;
}

export async function getAllUsers() {
  const token = localStorage.getItem("token");
  console.log("Token retrieved from localStorage:", token);
  const response = await fetch(`http://localhost:8080/users`, {
    method: "GET",
    headers: { 
      "Content-Type": "application/json",
      "Authorization": "Bearer " + token
    }
  });
  if (!response.ok) {
    throw new Error("Failed to fetch all users");
  }
  return response.json();
}
export async function getPreferredUsers() {
  const token = localStorage.getItem("token");

  const response = await fetch("http://localhost:8080/users/preferred", {
    method: "GET",
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  const data = await response.json();

  if (!response.ok) {
    throw new Error(data.message || "Erreur lors du chargement des utilisateurs préférés");
  }

  return data;
}
export async function getRecommendedUsers() {
  const token = localStorage.getItem("token");

  console.log("TOKEN POUR RECOMMANDATION :", token);

  const response = await fetch("http://localhost:8080/users/recommended", {
    method: "GET",
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    const errorText = await response.text();
    throw new Error(errorText || "Erreur serveur : " + response.status);
  }

  return await response.json();
}
export async function loadRecommendedUsers() {
  try {
    const data = await getRecommendedUsers();

    console.log("DATA REÇUE :", data);

    setUsers(data);
  } catch (error) {
    console.error(error);
    setErreur("Impossible de charger les recommandations");
  }
}