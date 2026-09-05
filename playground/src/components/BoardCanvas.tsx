import { useMemo } from 'react';
import { motion } from 'framer-motion';

const CELL_SIZE = 54;
const BOARD_CELLS = 10;
const BOARD_PX = CELL_SIZE * BOARD_CELLS;

const PLAYER_COLORS = ['#3b82f6', '#ef4444', '#22c55e', '#a855f7'];
const PLAYER_EMOJIS = ['🔵', '🔴', '🟢', '🟣'];

function cellToGrid(cell: number): { row: number; col: number } {
  const index = cell - 1;
  const rowFromBottom = Math.floor(index / BOARD_CELLS);
  const colInRow = index % BOARD_CELLS;
  const col = rowFromBottom % 2 === 0 ? colInRow : BOARD_CELLS - 1 - colInRow;
  const row = BOARD_CELLS - 1 - rowFromBottom;
  return { row, col };
}

function cellToPixel(cell: number) {
  const { row, col } = cellToGrid(cell);
  return {
    x: col * CELL_SIZE + CELL_SIZE / 2,
    y: row * CELL_SIZE + CELL_SIZE / 2,
  };
}

interface SnakePath {
  from: number;
  to: number;
}

interface LadderPath {
  from: number;
  to: number;
}

function SnakeSVG({ from, to }: SnakePath) {
  const head = cellToPixel(from);
  const tail = cellToPixel(to);
  const dx = tail.x - head.x;
  const dy = tail.y - head.y;
  const len = Math.sqrt(dx * dx + dy * dy) || 1;
  const perp = { x: (-dy / len) * 30, y: (dx / len) * 30 };
  const c1 = { x: head.x + dx / 3 + perp.x, y: head.y + dy / 3 + perp.y };
  const c2 = { x: head.x + (2 * dx) / 3 - perp.x, y: head.y + (2 * dy) / 3 - perp.y };
  const d = `M ${head.x} ${head.y} C ${c1.x} ${c1.y} ${c2.x} ${c2.y} ${tail.x} ${tail.y}`;
  return (
    <g>
      <path d={d} stroke="#ef4444" strokeWidth={6} fill="none" strokeLinecap="round" opacity={0.85} />
      <path d={d} stroke="#fca5a5" strokeWidth={2} fill="none" strokeLinecap="round" opacity={0.5} />
      {/* Head circle */}
      <circle cx={head.x} cy={head.y} r={7} fill="#ef4444" opacity={0.9} />
      <circle cx={head.x} cy={head.y} r={4} fill="#fee2e2" />
      {/* Tail arrow */}
      <circle cx={tail.x} cy={tail.y} r={5} fill="#dc2626" opacity={0.7} />
    </g>
  );
}

function LadderSVG({ from, to }: LadderPath) {
  const bottom = cellToPixel(from);
  const top = cellToPixel(to);
  const dx = top.x - bottom.x;
  const dy = top.y - bottom.y;
  const len = Math.sqrt(dx * dx + dy * dy) || 1;
  const perp = { x: (-dy / len) * 7, y: (dx / len) * 7 };
  const l1 = { x1: bottom.x + perp.x, y1: bottom.y + perp.y, x2: top.x + perp.x, y2: top.y + perp.y };
  const l2 = { x1: bottom.x - perp.x, y1: bottom.y - perp.y, x2: top.x - perp.x, y2: top.y - perp.y };
  const rungs = [0.2, 0.4, 0.6, 0.8];
  return (
    <g>
      <line {...l1} stroke="#92400e" strokeWidth={4} strokeLinecap="round" opacity={0.9} />
      <line {...l2} stroke="#92400e" strokeWidth={4} strokeLinecap="round" opacity={0.9} />
      {rungs.map((t, i) => (
        <line
          key={i}
          x1={l1.x1 + (l1.x2 - l1.x1) * t}
          y1={l1.y1 + (l1.y2 - l1.y1) * t}
          x2={l2.x1 + (l2.x2 - l2.x1) * t}
          y2={l2.y1 + (l2.y2 - l2.y1) * t}
          stroke="#b45309"
          strokeWidth={3}
          strokeLinecap="round"
          opacity={0.8}
        />
      ))}
      {/* Glow at base and top */}
      <circle cx={bottom.x} cy={bottom.y} r={6} fill="#fbbf24" opacity={0.6} />
      <circle cx={top.x} cy={top.y} r={6} fill="#22c55e" opacity={0.6} />
    </g>
  );
}

interface PlayerToken {
  name: string;
  position: number;
  colorIndex: number;
}

interface Props {
  snakes: Map<number, number>;
  ladders: Map<number, number>;
  players: PlayerToken[];
  highlightCell?: number;
}

const CELL_COLORS = [
  ['#d1fae5', '#a7f3d0'],
  ['#dbeafe', '#bfdbfe'],
];

export default function BoardCanvas({ snakes, ladders, players, highlightCell }: Props) {
  const cells = useMemo(() => {
    const arr: number[][] = [];
    for (let r = 0; r < BOARD_CELLS; r++) {
      const row: number[] = [];
      for (let c = 0; c < BOARD_CELLS; c++) {
        const rowFromBottom = BOARD_CELLS - 1 - r;
        const col = rowFromBottom % 2 === 0 ? c : BOARD_CELLS - 1 - c;
        const num = rowFromBottom * BOARD_CELLS + col + 1;
        row.push(num);
      }
      arr.push(row);
    }
    return arr;
  }, []);

  const snakeEntries = useMemo(() => Array.from(snakes.entries()), [snakes]);
  const ladderEntries = useMemo(() => Array.from(ladders.entries()), [ladders]);

  const snakeCells = useMemo(() => new Set(snakes.keys()), [snakes]);
  const ladderCells = useMemo(() => new Set(ladders.keys()), [ladders]);

  const playersByCell = useMemo(() => {
    const map = new Map<number, PlayerToken[]>();
    for (const p of players) {
      const pos = p.position;
      if (!map.has(pos)) map.set(pos, []);
      map.get(pos)!.push(p);
    }
    return map;
  }, [players]);

  return (
    <div style={{ position: 'relative', display: 'inline-block' }}>
      {/* Grid */}
      <div
        style={{
          display: 'grid',
          gridTemplateColumns: `repeat(${BOARD_CELLS}, ${CELL_SIZE}px)`,
          gridTemplateRows: `repeat(${BOARD_CELLS}, ${CELL_SIZE}px)`,
          border: '3px solid #6ee7b7',
          borderRadius: 12,
          overflow: 'hidden',
          boxShadow: '0 8px 32px rgba(16,185,129,0.15)',
        }}
      >
        {cells.flatMap((row, r) =>
          row.map((num, c) => {
            const isSnake = snakeCells.has(num);
            const isLadder = ladderCells.has(num);
            const isHighlight = num === highlightCell;
            const isWin = num === 100;
            let bg = CELL_COLORS[(r + c) % 2][0];
            if (isSnake) bg = '#fee2e2';
            if (isLadder) bg = '#fef9c3';
            if (isWin) bg = '#fef08a';
            if (isHighlight) bg = '#fdba74';

            return (
              <div
                key={`${r}-${c}`}
                style={{
                  width: CELL_SIZE,
                  height: CELL_SIZE,
                  background: bg,
                  display: 'flex',
                  alignItems: 'flex-start',
                  justifyContent: 'flex-end',
                  padding: '2px 3px',
                  position: 'relative',
                  border: '0.5px solid rgba(0,0,0,0.06)',
                  transition: 'background 0.3s',
                }}
              >
                <span
                  style={{
                    fontSize: 9,
                    fontWeight: 600,
                    color: isWin ? '#854d0e' : '#6b7280',
                    lineHeight: 1,
                    userSelect: 'none',
                  }}
                >
                  {num}
                </span>
                {isWin && (
                  <span style={{ position: 'absolute', bottom: 4, left: '50%', transform: 'translateX(-50%)', fontSize: 18 }}>
                    🏆
                  </span>
                )}
              </div>
            );
          })
        )}
      </div>

      {/* SVG overlay for snakes and ladders */}
      <svg
        style={{
          position: 'absolute',
          top: 3,
          left: 3,
          pointerEvents: 'none',
        }}
        width={BOARD_PX}
        height={BOARD_PX}
      >
        {ladderEntries.map(([from, to]) => (
          <LadderSVG key={`ladder-${from}`} from={from} to={to} />
        ))}
        {snakeEntries.map(([from, to]) => (
          <SnakeSVG key={`snake-${from}`} from={from} to={to} />
        ))}
      </svg>

      {/* Player tokens */}
      <svg
        style={{
          position: 'absolute',
          top: 3,
          left: 3,
          pointerEvents: 'none',
        }}
        width={BOARD_PX}
        height={BOARD_PX}
      >
        {players
          .filter((p) => p.position > 0)
          .map((player) => {
            const sameCellPlayers = playersByCell.get(player.position) || [];
            const idx = sameCellPlayers.findIndex((p) => p.name === player.name);
            const total = sameCellPlayers.length;
            const { x, y } = cellToPixel(player.position);
            const offsetX = total > 1 ? (idx - (total - 1) / 2) * 14 : 0;
            return (
              <motion.g
                key={player.name}
                initial={false}
                animate={{ cx: x + offsetX, cy: y }}
                transition={{ type: 'spring', stiffness: 200, damping: 20 }}
              >
                <motion.circle
                  cx={x + offsetX}
                  cy={y}
                  r={14}
                  fill={PLAYER_COLORS[player.colorIndex]}
                  stroke="white"
                  strokeWidth={2.5}
                  animate={{ cx: x + offsetX, cy: y }}
                  transition={{ type: 'spring', stiffness: 200, damping: 20 }}
                  style={{ filter: 'drop-shadow(0 2px 4px rgba(0,0,0,0.3))' }}
                />
                <motion.text
                  x={x + offsetX}
                  y={y + 1}
                  textAnchor="middle"
                  dominantBaseline="middle"
                  fontSize={13}
                  animate={{ x: x + offsetX, y: y + 1 }}
                  transition={{ type: 'spring', stiffness: 200, damping: 20 }}
                >
                  {PLAYER_EMOJIS[player.colorIndex]}
                </motion.text>
              </motion.g>
            );
          })}
      </svg>
    </div>
  );
}

export { PLAYER_COLORS, PLAYER_EMOJIS };
