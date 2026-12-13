import { UserManager } from "oidc-client-ts";

export const userManager = new UserManager({
  authority: "https://cognito-idp.us-east-2.amazonaws.com/us-east-2_A0j0pYcO4",
  client_id: "79hqghsi4vn9useobumchr2eml",
  redirect_uri: `${window.location.origin}/auth/callback`,
  response_type: "code",
  scope: "openid email profile",
});
