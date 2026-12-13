import { Link } from "react-router";

export default function LandingPage() {
  return (
    <>
      <h1>
        Landing Page! Explanation of the site. Explanation that access is
        controlled. For demo purposes, here is default credentials: ...
      </h1>
      <Link to="/caves">Sign in</Link>
    </>
  );
}
