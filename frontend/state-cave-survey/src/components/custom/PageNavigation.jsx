import {
  Pagination,
  PaginationContent,
  PaginationItem,
  PaginationNext,
  PaginationPrevious,
} from "@/components/ui/pagination";

const DISABLED_PROPS = {
  "aria-disabled": true,
  tabIndex: -1,
  className: "pointer-events-none opacity-50",
};

export default function PageNavigation({ page, totalPages, className }) {
  const isFirst = page <= 1;
  const isLast = page >= totalPages;

  return (
    <Pagination className={className}>
      <PaginationContent className="gap-3">
        <PaginationItem>
          <PaginationPrevious
            text="Back"
            to={`?page=${isFirst ? 1 : page - 1}`}
            {...(isFirst && DISABLED_PROPS)}
          />
        </PaginationItem>

        <PaginationItem className="min-w-28 text-center text-sm text-muted-foreground tabular-nums">
          Page {page} of {totalPages}
        </PaginationItem>

        <PaginationItem>
          <PaginationNext
            text="Next"
            to={`?page=${isLast ? totalPages : page + 1}`}
            {...(isLast && DISABLED_PROPS)}
          />
        </PaginationItem>
      </PaginationContent>
    </Pagination>
  );
}
