import { replace } from "react-router";
import { userManager } from "./userManager";

export async function authMiddleware({ request }, next) {
  const url = new URL(request.url);

  const isRedirectedFromCognitoLogin =
    url.searchParams.has("code") && url.searchParams.has("state");
  if (isRedirectedFromCognitoLogin) {
    const user = await userManager.signinRedirectCallback(url.href);
    throw replace(user.state?.returnTo ?? "/");
  }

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
