import { queryOptions, useSuspenseQuery } from "@tanstack/react-query";
import { Link, useNavigation, useSearchParams } from "react-router";

import { fetchCaves } from "../api/caves";
import CaveCard from "../components/custom/CaveCard";
import PageNavigation from "../components/custom/PageNavigation";
import { cn } from "@/lib/utils";

// TO BE CUSTOMIZABLE LATER
const PAGE_SIZE = 20;

function parsePage(searchParams) {
  const page = Number.parseInt(searchParams.get("page"), 10);
  return Number.isInteger(page) && page >= 1 ? page : 1;
}

function getQueryOptions(page) {
  return queryOptions({
    queryKey: ["caves", { page, limit: PAGE_SIZE }],
    queryFn: () => fetchCaves({ page: page - 1, limit: PAGE_SIZE }),
  });
}

export function cavesLoader(queryClient, request) {
  const page = parsePage(new URL(request.url).searchParams);
  return queryClient.query(getQueryOptions(page));
}

export default function CavesPage() {
  const [searchParams] = useSearchParams();
  const page = parsePage(searchParams);
  const { data } = useSuspenseQuery(getQueryOptions(page));
  const { totalElements, totalPages } = data.page;

  const navigation = useNavigation();
  const isLoading = navigation.state === "loading";

  if (data.content.length === 0) {
    return (
      <div className="py-16 text-center text-muted-foreground">
        {totalElements === 0 ? (
          "No caves found."
        ) : (
          <>
            There is no page {page}.{" "}
            <Link to="?page=1" className="text-foreground underline">
              Go to the first page
            </Link>
          </>
        )}
      </div>
    );
  }

  const first = (page - 1) * PAGE_SIZE + 1;
  const last = first + data.content.length - 1;

  return (
    <div
      className={cn(
        "flex flex-col gap-6 transition-opacity",
        isLoading && "opacity-60",
      )}
    >
      <div className="flex flex-wrap items-center justify-between gap-4">
        <p className="text-sm text-muted-foreground tabular-nums">
          Showing {first}–{last} of {totalElements} caves
        </p>
        <PageNavigation
          page={page}
          totalPages={totalPages}
          className="mx-0 w-auto"
        />
      </div>
      <ul className="grid grid-cols-[repeat(auto-fill,minmax(min(28rem,100%),1fr))] gap-6">
        {data.content.map((cave) => (
          <li key={cave.externalId}>
            <CaveCard cave={cave} />
          </li>
        ))}
      </ul>
      <PageNavigation page={page} totalPages={totalPages} className="pt-2" />
    </div>
  );
}
