import { userManager } from "../auth/userManager";

export async function fetchCaves() {
  const user = await userManager.getUser();
  const response = await fetch("/api/v1/cave", {
    headers: {
      Authorization: `Bearer ${user?.access_token}`,
    },
  });
  if (!response.ok) {
    const error = new Error("An error occurred fetching caves");
    error.code = response.status;
    error.info = await response.json();
    throw error;
  }

  return await response.json();
}
