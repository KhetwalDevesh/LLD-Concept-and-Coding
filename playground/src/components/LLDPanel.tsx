import { useState } from 'react';
import { motion } from 'framer-motion';
import { CodeBlock, Tabs } from 'animal-island-ui';

const CLASSES = [
  {
    id: 'Game',
    name: 'Game',
    pattern: 'Builder',
    patternColor: '#6366f1',
    description: 'Orchestrates the game. Uses Builder pattern for flexible construction.',
    code: `class Game {
  private board: Board;
  private players: Player[];
  private dice: Dice;
  private status: GameStatus;
  private winner: Player | null;

  takeTurn(): GameEvent[] {
    const roll = this.dice.roll();
    const next = player.getPosition() + roll;
    const final = this.board.getFinalPosition(next);
    player.setPosition(final);
    if (roll === 6) /* bonus turn */;
  }

  // ─── Builder Pattern ──────────────────
  static Builder = class {
    setBoard(size, entities): this
    setPlayers(names: string[]): this
    setDice(dice: Dice): this
    build(): Game
  };
}`,
  },
  {
    id: 'Board',
    name: 'Board',
    pattern: 'Encapsulation',
    patternColor: '#059669',
    description: 'Holds the grid. Encapsulates snake/ladder resolution inside getFinalPosition().',
    code: `class Board {
  private readonly size: number;
  private readonly snakesAndLadders: Map<number, number>;

  constructor(size: number, entities: BoardEntity[]) {
    for (const e of entities)
      this.snakesAndLadders.set(e.getStart(), e.getEnd());
  }

  // Key encapsulation: caller just asks for
  // final position — doesn't know if snake/ladder
  getFinalPosition(position: number): number {
    return this.snakesAndLadders.get(position)
      ?? position;
  }
}`,
  },
  {
    id: 'BoardEntity',
    name: 'BoardEntity',
    pattern: 'Abstract Class',
    patternColor: '#d97706',
    description: 'Abstract base for Snake and Ladder. Forces subclasses to validate invariants.',
    code: `abstract class BoardEntity {
  private readonly start: number;
  private readonly end: number;

  constructor(start: number, end: number) {
    this.start = start;
    this.end = end;
  }

  getStart(): number { return this.start; }
  getEnd(): number   { return this.end; }
}

// Polymorphism: Board only knows BoardEntity[]
// Snake/Ladder add their own validation`,
  },
  {
    id: 'Snake',
    name: 'Snake',
    pattern: 'Inheritance',
    patternColor: '#ef4444',
    description: 'Extends BoardEntity. Validates head > tail (must go downward).',
    code: `class Snake extends BoardEntity {
  constructor(start: number, end: number) {
    super(start, end);
    // Invariant: head must be higher than tail
    if (start <= end)
      throw new Error(
        'Snake head must be higher than tail'
      );
  }
}`,
  },
  {
    id: 'Ladder',
    name: 'Ladder',
    pattern: 'Inheritance',
    patternColor: '#92400e',
    description: 'Extends BoardEntity. Validates bottom < top (must go upward).',
    code: `class Ladder extends BoardEntity {
  constructor(start: number, end: number) {
    super(start, end);
    // Invariant: bottom must be lower than top
    if (start >= end)
      throw new Error(
        'Ladder bottom must be lower than top'
      );
  }
}`,
  },
  {
    id: 'Player',
    name: 'Player',
    pattern: 'Encapsulation',
    patternColor: '#0891b2',
    description: 'Encapsulates player state. Position is private — updated only via setPosition().',
    code: `class Player {
  private readonly name: string;
  private position: number = 0;

  getName(): string { return this.name; }
  getPosition(): number { return this.position; }
  setPosition(p: number): void { this.position = p; }
}`,
  },
  {
    id: 'Dice',
    name: 'Dice',
    pattern: 'Single Responsibility',
    patternColor: '#7c3aed',
    description: 'One job: roll a random number between min and max. Nothing else.',
    code: `class Dice {
  private readonly minValue: number;
  private readonly maxValue: number;

  constructor(min = 1, max = 6) {
    this.minValue = min;
    this.maxValue = max;
  }

  roll(): number {
    return Math.floor(
      Math.random() * (this.maxValue - this.minValue + 1)
    ) + this.minValue;
  }
}`,
  },
  {
    id: 'GameStatus',
    name: 'GameStatus',
    pattern: 'Enum',
    patternColor: '#be185d',
    description: 'Enum replaces magic strings. State machine: NOT_STARTED → IN_PROGRESS → FINISHED.',
    code: `enum GameStatus {
  NOT_STARTED = 'NOT_STARTED',
  IN_PROGRESS = 'IN_PROGRESS',
  FINISHED    = 'FINISHED',
}

// Usage in Game.play():
// if (status !== GameStatus.IN_PROGRESS) return;`,
  },
];

const TREE_NODES = [
  { id: 'Game', depth: 0, label: 'Game 🎮', patternColor: '#6366f1' },
  { id: 'Board', depth: 1, label: '├─ Board 📋', patternColor: '#059669' },
  { id: 'BoardEntity', depth: 1, label: '├─ BoardEntity 🧱', patternColor: '#d97706' },
  { id: 'Snake', depth: 2, label: '│  ├─ Snake 🐍', patternColor: '#ef4444' },
  { id: 'Ladder', depth: 2, label: '│  └─ Ladder 🪜', patternColor: '#92400e' },
  { id: 'Player', depth: 1, label: '├─ Player 👤', patternColor: '#0891b2' },
  { id: 'Dice', depth: 1, label: '├─ Dice 🎲', patternColor: '#7c3aed' },
  { id: 'GameStatus', depth: 1, label: '└─ GameStatus ✅', patternColor: '#be185d' },
];

interface Props {
  activeClass?: string | null;
}

export default function LLDPanel({ activeClass }: Props) {
  const [selectedClass, setSelectedClass] = useState<string>('Game');
  const displayClass = activeClass || selectedClass;
  const classInfo = CLASSES.find((c) => c.id === displayClass) || CLASSES[0];

  const tabItems = [
    {
      key: 'tree',
      label: '🌳 Class Tree',
      children: (
        <div style={{ fontFamily: 'monospace', fontSize: 13 }}>
          {TREE_NODES.map((node) => (
            <motion.div
              key={node.id}
              whileHover={{ scale: 1.02, x: 4 }}
              onClick={() => setSelectedClass(node.id)}
              style={{
                padding: '5px 8px',
                borderRadius: 6,
                cursor: 'pointer',
                background: displayClass === node.id ? `${node.patternColor}22` : 'transparent',
                border: displayClass === node.id ? `1.5px solid ${node.patternColor}` : '1.5px solid transparent',
                color: displayClass === node.id ? node.patternColor : '#374151',
                fontWeight: displayClass === node.id ? 700 : 400,
                marginBottom: 2,
                paddingLeft: 8 + node.depth * 12,
                transition: 'all 0.2s',
              }}
            >
              {node.label}
            </motion.div>
          ))}

          <div style={{ marginTop: 16, padding: '10px', background: '#f8fafc', borderRadius: 8, border: '1px solid #e2e8f0' }}>
            <div style={{ fontSize: 11, fontWeight: 700, color: '#6b7280', marginBottom: 6, textTransform: 'uppercase', letterSpacing: 1 }}>
              Design Patterns Used
            </div>
            {[
              { tag: 'Builder', color: '#6366f1', desc: 'Game.Builder' },
              { tag: 'Abstract Class', color: '#d97706', desc: 'BoardEntity' },
              { tag: 'Inheritance', color: '#ef4444', desc: 'Snake, Ladder' },
              { tag: 'Enum', color: '#be185d', desc: 'GameStatus' },
              { tag: 'Queue', color: '#0891b2', desc: 'Turn management' },
              { tag: 'Encapsulation', color: '#059669', desc: 'Board, Player' },
            ].map(({ tag, color, desc }) => (
              <div key={tag} style={{ display: 'flex', alignItems: 'center', gap: 8, marginBottom: 4 }}>
                <span
                  style={{
                    background: `${color}22`,
                    border: `1px solid ${color}`,
                    color,
                    borderRadius: 4,
                    padding: '1px 6px',
                    fontSize: 10,
                    fontWeight: 700,
                    whiteSpace: 'nowrap',
                  }}
                >
                  {tag}
                </span>
                <span style={{ fontSize: 11, color: '#6b7280' }}>{desc}</span>
              </div>
            ))}
          </div>
        </div>
      ),
    },
    {
      key: 'code',
      label: '💻 Code',
      children: (
        <div>
          <div style={{ marginBottom: 10, display: 'flex', alignItems: 'center', gap: 8 }}>
            <span
              style={{
                background: `${classInfo.patternColor}22`,
                border: `1.5px solid ${classInfo.patternColor}`,
                color: classInfo.patternColor,
                borderRadius: 6,
                padding: '2px 10px',
                fontSize: 12,
                fontWeight: 700,
              }}
            >
              {classInfo.pattern}
            </span>
            <span style={{ fontSize: 13, fontWeight: 700, color: '#1e293b' }}>{classInfo.name}</span>
          </div>
          <p style={{ fontSize: 12, color: '#6b7280', marginBottom: 10, lineHeight: 1.5 }}>
            {classInfo.description}
          </p>
          <CodeBlock code={classInfo.code} />
        </div>
      ),
    },
  ];

  return (
    <div style={{ height: '100%', display: 'flex', flexDirection: 'column', gap: 12 }}>
      <div style={{ display: 'flex', alignItems: 'center', gap: 8 }}>
        <span style={{ fontSize: 20 }}>🌿</span>
        <span style={{ fontSize: 16, fontWeight: 800, color: '#1e293b' }}>LLD Explorer</span>
        {activeClass && (
          <motion.span
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            style={{
              background: '#fef9c3',
              border: '1px solid #fde047',
              borderRadius: 6,
              padding: '1px 8px',
              fontSize: 11,
              color: '#854d0e',
              fontWeight: 600,
            }}
          >
            ● active: {activeClass}
          </motion.span>
        )}
      </div>

      <Tabs
        items={tabItems}
        defaultActiveKey="tree"
        leafAnimation
        shadow
      />
    </div>
  );
}
