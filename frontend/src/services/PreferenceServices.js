export async function saveAgePreference(agePreference) {
  const token = localStorage.getItem("token");

  const response = await fetch("http://localhost:8080/preferences", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      Authorization: `Bearer ${token}`,
    },
    body: JSON.stringify({
      agePreference: Number(agePreference),
    }),
  });

  const data = await response.json();

  if (!response.ok) {
    throw new Error(data.message || "Erreur lors de l'enregistrement");
  }

  return data;
}