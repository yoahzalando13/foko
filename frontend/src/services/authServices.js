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