import { useEffect, useRef } from "react";

type Size = "small" | "medium" | "large";
type Variant = "full" | "icon" | "wordmark";
type Theme = "dark" | "light";

interface YukthiLogoProps {
  variant?: Variant;
  size?: Size;
  theme?: Theme;
  animated?: boolean;
}

const sizeMap: Record<Size, { icon: number; fontSize: number; gap: number; tagSize: number }> = {
  small: { icon: 40, fontSize: 22, gap: 10, tagSize: 9 },
  medium: { icon: 56, fontSize: 32, gap: 14, tagSize: 11 },
  large: { icon: 96, fontSize: 54, gap: 20, tagSize: 14 },
};

function IconMark({ size, theme = "dark" }: { size: number; theme?: Theme }) {
  const uid = useRef(`yukthi-${Math.random().toString(36).slice(2, 8)}`).current;

  return (
    <svg
      width={size}
      height={size}
      viewBox="0 0 100 100"
      fill="none"
      xmlns="http://www.w3.org/2000/svg"
      style={{ display: "block", flexShrink: 0 }}
    >
      <defs>
        <linearGradient id={`${uid}-g1`} x1="0%" y1="0%" x2="100%" y2="100%">
          <stop offset="0%" stopColor="#7C3AED" />
          <stop offset="50%" stopColor="#6366F1" />
          <stop offset="100%" stopColor="#3B82F6" />
        </linearGradient>
        <linearGradient id={`${uid}-g2`} x1="0%" y1="0%" x2="100%" y2="100%">
          <stop offset="0%" stopColor="#A78BFA" />
          <stop offset="100%" stopColor="#60A5FA" />
        </linearGradient>
        <linearGradient id={`${uid}-g3`} x1="100%" y1="0%" x2="0%" y2="100%">
          <stop offset="0%" stopColor="#C4B5FD" />
          <stop offset="100%" stopColor="#93C5FD" />
        </linearGradient>
        <filter id={`${uid}-glow`}>
          <feGaussianBlur stdDeviation="1.5" result="coloredBlur" />
          <feMerge>
            <feMergeNode in="coloredBlur" />
            <feMergeNode in="SourceGraphic" />
          </feMerge>
        </filter>
        <radialGradient id={`${uid}-bg`} cx="50%" cy="50%" r="50%">
          <stop offset="0%" stopColor={theme === "dark" ? "#1E1B4B" : "#EDE9FE"} />
          <stop offset="100%" stopColor={theme === "dark" ? "#0F0A1E" : "#DDD6FE"} />
        </radialGradient>
      </defs>

      <rect width="100" height="100" rx="24" fill={`url(#${uid}-bg)`} />

      <rect width="100" height="100" rx="24" fill="none"
        stroke={`url(#${uid}-g1)`} strokeWidth="1.5" opacity="0.6" />

      <polygon
        points="50,12 86,32 86,68 50,88 14,68 14,32"
        fill="none"
        stroke={`url(#${uid}-g1)`}
        strokeWidth="3"
        strokeLinejoin="round"
        opacity="0.35"
      />

      <polygon
        points="50,24 76,38 76,62 50,76 24,62 24,38"
        fill={`url(#${uid}-g1)`}
        opacity="0.12"
      />

      <line x1="50" y1="24" x2="50" y2="76"
        stroke={`url(#${uid}-g2)`} strokeWidth="1.2" opacity="0.4" />
      <line x1="24" y1="38" x2="76" y2="62"
        stroke={`url(#${uid}-g2)`} strokeWidth="1.2" opacity="0.4" />
      <line x1="76" y1="38" x2="24" y2="62"
        stroke={`url(#${uid}-g2)`} strokeWidth="1.2" opacity="0.4" />

      <g filter={`url(#${uid}-glow)`}>
        <polyline
          points="26,62 38,48 47,56 62,36 74,42"
          fill="none"
          stroke={`url(#${uid}-g2)`}
          strokeWidth="4"
          strokeLinecap="round"
          strokeLinejoin="round"
        />
      </g>

      <g filter={`url(#${uid}-glow)`}>
        <circle cx="26" cy="62" r="3.5" fill={`url(#${uid}-g3)`} />
        <circle cx="38" cy="48" r="3" fill={`url(#${uid}-g2)`} />
        <circle cx="47" cy="56" r="3" fill={`url(#${uid}-g2)`} />
        <circle cx="62" cy="36" r="3" fill={`url(#${uid}-g2)`} />
        <circle cx="74" cy="42" r="4.5" fill={`url(#${uid}-g1)`} />
      </g>

      <polygon
        points="74,42 80,38 80,46"
        fill={`url(#${uid}-g1)`}
        opacity="0.9"
      />

      <g filter={`url(#${uid}-glow)`}>
        <circle cx="50" cy="50" r="5" fill={`url(#${uid}-g1)`} opacity="0.25" />
        <circle cx="50" cy="50" r="2.5" fill={`url(#${uid}-g2)`} />
      </g>
    </svg>
  );
}

function WordmarkText({
  fontSize,
  theme = "dark",
}: {
  fontSize: number;
  theme?: Theme;
}) {
  const uid = useRef(`wm-${Math.random().toString(36).slice(2, 8)}`).current;
  const textColor = theme === "dark" ? "#F5F3FF" : "#1E1B4B";

  return (
    <svg
      viewBox="0 0 220 60"
      height={fontSize * 1.4}
      style={{ display: "block", width: "auto" }}
      xmlns="http://www.w3.org/2000/svg"
    >
      <defs>
        <linearGradient id={`${uid}-tg`} x1="0%" y1="0%" x2="100%" y2="0%">
          <stop offset="0%" stopColor="#7C3AED" />
          <stop offset="50%" stopColor="#818CF8" />
          <stop offset="100%" stopColor="#3B82F6" />
        </linearGradient>
      </defs>

      <text
        x="0"
        y="42"
        fontFamily="'Inter', 'Segoe UI', system-ui, sans-serif"
        fontWeight="800"
        fontSize="44"
        letterSpacing="-1"
        fill={`url(#${uid}-tg)`}
      >
        YUKTHI
      </text>

      <text
        x="1"
        y="57"
        fontFamily="'Inter', 'Segoe UI', system-ui, sans-serif"
        fontWeight="400"
        fontSize="11"
        letterSpacing="3.5"
        fill={textColor}
        opacity="0.65"
      >
        PLACEMENT READINESS
      </text>
    </svg>
  );
}

export default function YukthiLogo({
  variant = "full",
  size = "medium",
  theme = "dark",
  animated = true,
}: YukthiLogoProps) {
  const { icon, fontSize, gap } = sizeMap[size];

  if (variant === "icon") {
    return (
      <div
        style={{
          display: "inline-flex",
          animation: animated ? "fadeIn 0.6s ease" : undefined,
        }}
      >
        <IconMark size={icon} theme={theme} />
      </div>
    );
  }

  if (variant === "wordmark") {
    return (
      <div
        style={{
          display: "inline-flex",
          animation: animated ? "fadeIn 0.6s ease" : undefined,
        }}
      >
        <WordmarkText fontSize={fontSize} theme={theme} />
      </div>
    );
  }

  return (
    <div
      style={{
        display: "inline-flex",
        alignItems: "center",
        gap: gap,
        animation: animated ? "fadeIn 0.6s ease" : undefined,
      }}
    >
      <IconMark size={icon} theme={theme} />
      <WordmarkText fontSize={fontSize} theme={theme} />
    </div>
  );
}
