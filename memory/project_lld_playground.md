---
name: project-lld-playground
description: Interactive React frontend playground for LLD patterns — Snake & Ladder first, more games to follow
metadata:
  type: project
---

React + TypeScript Vite app at `playground/` inside the repo. Uses `animal-island-ui` (Animal Crossing aesthetic) + `framer-motion`.

**Why:** User wants interactive visual learning for each LLD template in the repo.

**How to apply:** Each new LLD game/system gets its own playground page. Follow the Snake & Ladder structure: TypeScript classes mirror Java exactly, React UI shows LLD panel + playable game.

## Architecture

- `src/lld/` — Pure TypeScript LLD classes (mirror Java exactly)
  - `enums/GameStatus.ts` — const + type pattern (NOT enum, erasableSyntaxOnly)
  - `models/` — BoardEntity (abstract), Snake, Ladder, Dice, Player, Board
  - `Game.ts` — Builder pattern, GameEvent type, step-by-step takeTurn()
- `src/components/` — React UI
  - `BoardCanvas.tsx` — SVG board with snake/ladder paths, animated player tokens
  - `DiceRoller.tsx` — Animated dice using framer-motion
  - `GameLog.tsx` — Scrolling event log with AnimatePresence
  - `LLDPanel.tsx` — Class tree + CodeBlock tabs (animal-island-ui Tabs)
  - `GameSetup.tsx` — Player config + Builder pattern display
  - `App.tsx` — 3-col layout: LLD panel | board | controls+log

## Key constraints

- `erasableSyntaxOnly: true` — use `const + type` pattern, NOT TypeScript `enum`
- `verbatimModuleSyntax: true` — use `import type` for type-only imports
- `noUnusedLocals/Parameters: true` — no unused imports
- animal-island-ui needs `declare module 'animal-island-ui/style'` in `declarations.d.ts`

## Default board config

Snakes: 99→28, 85→43, 64→22, 56→10, 40→3
Ladders: 4→25, 18→60, 38→76, 54→92, 70→89
