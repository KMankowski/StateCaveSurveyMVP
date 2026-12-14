import { QueryClient, QueryClientProvider } from "@tanstack/react-query";
import { createBrowserRouter, RouterProvider } from "react-router";

import { authMiddleware } from "./auth/authMiddleware";
import { callbackLoader } from "./auth/callbackLoader";
import RootLayoutPage from "./pages/RootLayoutPage";
import CavesPage, { cavesLoader } from "./pages/CavesPage";
import TripsPage from "./pages/TripsPage";
import PeoplePage from "./pages/PeoplePage";
import LandingPage from "./pages/LandingPage";

const queryClient = new QueryClient({
  defaultOptions: {
    queries: {
      staleTime: 60_000,
    },
  },
});

const router = createBrowserRouter([
  {
    path: "/",
    element: <LandingPage />,
  },
  {
    path: "auth/callback",
    loader: callbackLoader,
  },
  {
    element: <RootLayoutPage />,
    /* Why middleware instead of loader?
       Needs to run BEFORE the child loaders (not in parallel) */
    middleware: [authMiddleware],
    children: [
      {
        path: "caves",
        element: <CavesPage />,
        loader: ({ request }) => cavesLoader(queryClient, request),
      },
      {
        path: "trips",
        element: <TripsPage />,
      },
      {
        path: "people",
        element: <PeoplePage />,
      },
    ],
  },
]);

export default function App() {
  return (
    <QueryClientProvider client={queryClient}>
      <RouterProvider router={router} />
    </QueryClientProvider>
  );
}
