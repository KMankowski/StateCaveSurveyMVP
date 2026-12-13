import { StrictMode } from "react";
import { createRoot } from "react-dom/client";
import "./index.css";
import App from "./App.jsx";
import { AuthProvider } from "react-oidc-context";
import { userManager } from "./auth/userManager";

createRoot(document.getElementById("root")).render(
  <StrictMode>
    {/* why skipSigninCallback? after Cognito redirects from the login page
        back to our application, instead of AuthProvider automatically validating
        the "state" query parameter and automatically exchanging
        the "code" query parameter for a token, we will handle
        this ourself in React Router's top-level middleware */}
    <AuthProvider userManager={userManager} skipSigninCallback>
      <App />
    </AuthProvider>
  </StrictMode>,
);
