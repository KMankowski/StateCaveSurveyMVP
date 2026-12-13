import { replace } from "react-router";

import { userManager } from "./userManager";

/* Cognito redirects here after login with ?code=&state=.
   Validates the state, exchanges the code for JWT, then sends the user to the
   page they originally asked for. replace() swaps out the ?code= URL in history,
   so Back can't revisit an already-used (single-use) code. */
export async function callbackLoader({ request }) {
  const user = await userManager.signinRedirectCallback(request.url);
  throw replace(user.state?.returnTo ?? "/caves");
}
