import { userManager } from "./userManager";

export async function authMiddleware({ request }, next) {
  const url = new URL(request.url);

  const user = await userManager.getUser();
  const isAuthenticated = user && !user.expired;

  if (!isAuthenticated) {
    await userManager.signinRedirect({
      state: { returnTo: url.pathname + url.search },
    });

    /* Continuously load until the redirect to Cognito kicks in */
    return new Promise(() => {});
  }

  return next();
}
