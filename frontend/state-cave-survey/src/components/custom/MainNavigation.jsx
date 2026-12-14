import { NavLink, useMatch } from "react-router";
import { FileText, Layers, Users } from "lucide-react";
import { MarkGithubIcon } from "@primer/octicons-react";

import { Avatar, AvatarFallback } from "@/components/ui/avatar";
import { Button, buttonVariants } from "@/components/ui/button";
import {
  NavigationMenu,
  NavigationMenuItem,
  NavigationMenuLink,
  NavigationMenuList,
} from "@/components/ui/navigation-menu";
import { Separator } from "@/components/ui/separator";
import {
  Tooltip,
  TooltipContent,
  TooltipTrigger,
} from "@/components/ui/tooltip";
import { cn } from "@/lib/utils";
import { useAuth } from "react-oidc-context";

const NAV_ITEMS = [
  { to: "/caves", label: "Caves", icon: Layers },
  { to: "/trips", label: "Trips", icon: FileText },
  { to: "/people", label: "People", icon: Users },
];

const REPOSITORY_URL = "https://github.com/KMankowski/StateCaveSurveyMVP";

function NavItem({ to, label, icon: Icon }) {
  return (
    <NavigationMenuItem>
      <NavigationMenuLink
        active={Boolean(useMatch({ path: to, end: false }))}
        render={<NavLink to={to} />}
        className="border border-transparent px-3 py-1.5 font-medium text-muted-foreground hover:text-foreground data-active:border-emerald-500/30 data-active:bg-emerald-500/10 data-active:text-emerald-400 data-active:hover:bg-emerald-500/15"
      >
        <Icon />
        {label}
      </NavigationMenuLink>
    </NavigationMenuItem>
  );
}

export default function MainNavigation({ className }) {
  const { user } = useAuth();
  const { given_name, family_name } = user?.profile ?? {};
  const initials =
    `${given_name?.charAt(0) ?? ""}${family_name?.charAt(0) ?? ""}`.toUpperCase();

  return (
    <div className={cn("flex h-16 items-center gap-6", className)}>
      <NavigationMenu>
        <NavigationMenuList className="gap-1">
          {NAV_ITEMS.map((item) => (
            <NavItem key={item.to} {...item} />
          ))}
        </NavigationMenuList>
      </NavigationMenu>

      <div className="ml-auto flex items-center gap-4">
        <Tooltip>
          <TooltipTrigger
            render={
              <a
                href={REPOSITORY_URL}
                target="_blank"
                rel="noopener noreferrer"
                aria-label="View the project on GitHub (opens in a new tab)"
                className={cn(
                  buttonVariants({ variant: "outline", size: "icon-lg" }),
                  "text-muted-foreground",
                )}
              />
            }
          >
            <MarkGithubIcon />
          </TooltipTrigger>
          <TooltipContent side="bottom">View source on GitHub</TooltipContent>
        </Tooltip>

        <Separator
          orientation="vertical"
          className="data-vertical:h-6 data-vertical:self-center"
        />

        <Button
          variant="outline"
          className="h-auto gap-2 rounded-full py-1 pr-3 pl-1"
        >
          <Avatar size="sm" className="size-7">
            <AvatarFallback className="text-xs">{initials}</AvatarFallback>
          </Avatar>
          {given_name} {family_name}
        </Button>
      </div>
    </div>
  );
}
