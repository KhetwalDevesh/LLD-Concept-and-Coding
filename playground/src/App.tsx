import { useCallback, useEffect, useRef, useState } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import { Button, Card } from 'animal-island-ui';
import 'animal-island-ui/style';

import { Game } from './lld/Game';
import type { GameEvent } from './lld/Game';
import { GameStatus } from './lld/enums/GameStatus';
import GameSetup from './components/GameSetup';
import BoardCanvas, { PLAYER_COLORS, PLAYER_EMOJIS } from './components/BoardCanvas';
import DiceRoller from './components/DiceRoller';
import GameLog from './components/GameLog';
import LLDPanel from './components/LLDPanel';

interface GameSnapshot {
  players: Array<{ name: string; position: number }>;
  currentPlayerIndex: number;
  status: GameStatus;
  winner: string | null;
  events: GameEvent[];
  lastRoll: number | null;
  activeClass: string | null;
  highlightCell: number | undefined;
}

function snapshotGame(
  game: Game,
  lastRoll: number | null,
  activeClass: string | null,
  highlightCell?: number,
): GameSnapshot {
  return {
    players: game.players.map((p) => ({ name: p.getName(), position: p.getPosition() })),
    currentPlayerIndex: game.currentPlayerIndex_,
    status: game.status,
    winner: game.winner?.getName() ?? null,
    events: game.events,
    lastRoll,
    activeClass,
    highlightCell,
  };
}

const AUTO_PLAY_DELAY = 1200;

export default function App() {
  const gameRef = useRef<Game | null>(null);
  const [state, setState] = useState<GameSnapshot | null>(null);
  const [isRolling, setIsRolling] = useState(false);
  const [autoPlay, setAutoPlay] = useState(false);
  const autoPlayRef = useRef(false);

  const handleStart = useCallback((game: Game) => {
    gameRef.current = game;
    setState(snapshotGame(game, null, null));
  }, []);

  const handleRoll = useCallback(async () => {
    const game = gameRef.current;
    if (!game || isRolling) return;

    setIsRolling(true);
    await new Promise((r) => setTimeout(r, 600));

    const events = game.takeTurn();
    const roll = events.find((e) => e.type === 'ROLL')?.roll ?? null;
    const activeClass = events[events.length - 1]?.activeClass ?? null;
    const moveEvent = events.find((e) => e.to !== undefined);
    const highlightCell = moveEvent?.to;

    setState(snapshotGame(game, roll, activeClass, highlightCell));
    setIsRolling(false);
  }, [isRolling]);

  useEffect(() => {
    autoPlayRef.current = autoPlay;
  }, [autoPlay]);

  useEffect(() => {
    if (!autoPlay) return;
    if (state?.status === GameStatus.FINISHED) {
      setAutoPlay(false);
      return;
    }
    const timer = setTimeout(() => {
      if (autoPlayRef.current) handleRoll();
    }, AUTO_PLAY_DELAY);
    return () => clearTimeout(timer);
  }, [autoPlay, state, handleRoll]);

  const handleReset = () => {
    gameRef.current = null;
    setState(null);
    setAutoPlay(false);
    setIsRolling(false);
  };

  if (!state) {
    return <GameSetup onStart={handleStart} />;
  }

  const game = gameRef.current!;
  const snakes = new Map<number, number>();
  const ladders = new Map<number, number>();

  game.getBoard().getSnakesAndLadders().forEach((end, start) => {
    if (start > end) snakes.set(start, end);
    else ladders.set(start, end);
  });

  const currentPlayer = state.players[state.currentPlayerIndex];
  const currentColorIdx = state.currentPlayerIndex;
  const currentColor = PLAYER_COLORS[currentColorIdx];

  return (
    <div
      style={{
        minHeight: '100vh',
        background: 'linear-gradient(135deg, #f0fdf4 0%, #eff6ff 60%, #fdf4ff 100%)',
        fontFamily: '"Nunito", system-ui, sans-serif',
      }}
    >
      {/* Header */}
      <div
        style={{
          background: 'white',
          borderBottom: '1px solid #e2e8f0',
          padding: '12px 24px',
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'space-between',
          boxShadow: '0 1px 8px rgba(0,0,0,0.06)',
          position: 'sticky',
          top: 0,
          zIndex: 100,
        }}
      >
        <div style={{ display: 'flex', alignItems: 'center', gap: 12 }}>
          <span style={{ fontSize: 24 }}>🐍</span>
          <div>
            <div style={{ fontSize: 18, fontWeight: 900, color: '#1e293b', letterSpacing: -0.5 }}>
              Snake & Ladder
            </div>
            <div style={{ fontSize: 11, color: '#94a3b8', fontWeight: 600 }}>
              LLD Playground · AwesomeLLD Pattern
            </div>
          </div>
          <div style={{ display: 'flex', gap: 5, marginLeft: 8 }}>
            {['Builder', 'Abstract', 'Enum', 'Queue'].map((tag) => (
              <span
                key={tag}
                style={{
                  fontSize: 10,
                  fontWeight: 700,
                  color: '#6366f1',
                  background: '#eef2ff',
                  border: '1px solid #c7d2fe',
                  borderRadius: 4,
                  padding: '1px 6px',
                }}
              >
                {tag}
              </span>
            ))}
          </div>
        </div>

        <div style={{ display: 'flex', alignItems: 'center', gap: 10 }}>
          {state.status === GameStatus.IN_PROGRESS && (
            <Button
              type={autoPlay ? 'default' : 'primary'}
              onClick={() => setAutoPlay((v) => !v)}
              style={{
                borderRadius: 8,
                fontWeight: 700,
                background: autoPlay ? '#fef9c3' : '#6366f1',
                border: autoPlay ? '1.5px solid #fde047' : 'none',
                color: autoPlay ? '#854d0e' : 'white',
              }}
            >
              {autoPlay ? '⏸ Pause' : '▶ Auto Play'}
            </Button>
          )}
          <Button onClick={handleReset} style={{ borderRadius: 8, fontWeight: 700 }}>
            🔄 New Game
          </Button>
        </div>
      </div>

      {/* Main 3-col layout */}
      <div
        style={{
          display: 'grid',
          gridTemplateColumns: '300px 1fr 300px',
          gap: 14,
          padding: '14px 14px',
          maxWidth: 1280,
          margin: '0 auto',
        }}
      >
        {/* ── LEFT: LLD Panel ── */}
        <div
          style={{
            background: 'white',
            borderRadius: 16,
            padding: 16,
            boxShadow: '0 2px 12px rgba(0,0,0,0.06)',
            border: '1px solid #e2e8f0',
            height: 'fit-content',
            position: 'sticky',
            top: 70,
          }}
        >
          <LLDPanel activeClass={state.activeClass} />
        </div>

        {/* ── CENTER: Board ── */}
        <div style={{ display: 'flex', flexDirection: 'column', alignItems: 'center', gap: 14 }}>
          <AnimatePresence>
            {state.status === GameStatus.FINISHED && (
              <motion.div
                initial={{ opacity: 0, scale: 0.5, y: -20 }}
                animate={{ opacity: 1, scale: 1, y: 0 }}
                style={{
                  background: 'linear-gradient(135deg, #fef08a, #fde047)',
                  border: '2px solid #eab308',
                  borderRadius: 16,
                  padding: '16px 32px',
                  textAlign: 'center',
                  boxShadow: '0 8px 30px rgba(234,179,8,0.4)',
                  width: '100%',
                  maxWidth: 560,
                }}
              >
                <div style={{ fontSize: 36 }}>🏆</div>
                <div style={{ fontSize: 22, fontWeight: 900, color: '#78350f' }}>
                  {state.winner} Wins!
                </div>
                <div style={{ fontSize: 12, color: '#92400e', marginTop: 4 }}>
                  GameStatus.FINISHED — game over
                </div>
                <Button
                  type="primary"
                  onClick={handleReset}
                  style={{ marginTop: 12, background: '#78350f', border: 'none', borderRadius: 10 }}
                >
                  Play Again
                </Button>
              </motion.div>
            )}
          </AnimatePresence>

          <BoardCanvas
            snakes={snakes}
            ladders={ladders}
            players={state.players.map((p, i) => ({
              name: p.name,
              position: p.position,
              colorIndex: i,
            }))}
            highlightCell={state.highlightCell}
          />

          {/* Legend */}
          <div style={{ display: 'flex', gap: 14, flexWrap: 'wrap', justifyContent: 'center' }}>
            {[
              { color: '#fee2e2', label: '🐍 Snake cell' },
              { color: '#fef9c3', label: '🪜 Ladder cell' },
              { color: '#fef08a', label: '🏆 Win (100)' },
              { color: '#fdba74', label: '⬛ Last move' },
            ].map(({ color, label }) => (
              <div key={label} style={{ display: 'flex', alignItems: 'center', gap: 5, fontSize: 11, color: '#6b7280' }}>
                <div
                  style={{ width: 14, height: 14, background: color, borderRadius: 3, border: '1px solid #e5e7eb' }}
                />
                {label}
              </div>
            ))}
          </div>

          {/* Board stats */}
          <div
            style={{
              display: 'flex',
              gap: 10,
              background: 'white',
              borderRadius: 12,
              padding: '10px 20px',
              border: '1px solid #e2e8f0',
              boxShadow: '0 1px 6px rgba(0,0,0,0.04)',
            }}
          >
            <div style={{ textAlign: 'center' }}>
              <div style={{ fontSize: 18, fontWeight: 800, color: '#ef4444' }}>{snakes.size}</div>
              <div style={{ fontSize: 10, color: '#6b7280' }}>Snakes</div>
            </div>
            <div style={{ width: 1, background: '#e5e7eb' }} />
            <div style={{ textAlign: 'center' }}>
              <div style={{ fontSize: 18, fontWeight: 800, color: '#92400e' }}>{ladders.size}</div>
              <div style={{ fontSize: 10, color: '#6b7280' }}>Ladders</div>
            </div>
            <div style={{ width: 1, background: '#e5e7eb' }} />
            <div style={{ textAlign: 'center' }}>
              <div style={{ fontSize: 18, fontWeight: 800, color: '#6366f1' }}>{state.players.length}</div>
              <div style={{ fontSize: 10, color: '#6b7280' }}>Players</div>
            </div>
            <div style={{ width: 1, background: '#e5e7eb' }} />
            <div style={{ textAlign: 'center' }}>
              <div style={{ fontSize: 18, fontWeight: 800, color: '#059669' }}>
                {state.events.filter((e) => e.type === 'ROLL').length}
              </div>
              <div style={{ fontSize: 10, color: '#6b7280' }}>Turns</div>
            </div>
          </div>
        </div>

        {/* ── RIGHT: Controls + Log ── */}
        <div style={{ display: 'flex', flexDirection: 'column', gap: 12 }}>
          {/* Players */}
          <Card style={{ borderRadius: 14, border: '1px solid #e2e8f0' }}>
            <div style={{ padding: '14px 16px' }}>
              <div style={{ fontSize: 13, fontWeight: 800, color: '#1e293b', marginBottom: 10 }}>
                👥 Players — Queue
              </div>
              <div style={{ display: 'flex', flexDirection: 'column', gap: 8 }}>
                {state.players.map((p, i) => {
                  const isCurrentTurn =
                    i === state.currentPlayerIndex && state.status === GameStatus.IN_PROGRESS;
                  const color = PLAYER_COLORS[i];
                  return (
                    <motion.div
                      key={p.name}
                      animate={isCurrentTurn ? { scale: [1, 1.02, 1] } : { scale: 1 }}
                      transition={{ repeat: isCurrentTurn ? Infinity : 0, duration: 2 }}
                      style={{
                        display: 'flex',
                        alignItems: 'center',
                        gap: 10,
                        padding: '8px 12px',
                        borderRadius: 10,
                        background: isCurrentTurn ? `${color}18` : '#f8fafc',
                        border: isCurrentTurn ? `2px solid ${color}` : '2px solid transparent',
                        transition: 'all 0.3s',
                      }}
                    >
                      <span style={{ fontSize: 18 }}>{PLAYER_EMOJIS[i]}</span>
                      <div style={{ flex: 1 }}>
                        <div
                          style={{
                            fontSize: 13,
                            fontWeight: 700,
                            color: isCurrentTurn ? color : '#374151',
                          }}
                        >
                          {p.name}
                          {isCurrentTurn && (
                            <span style={{ fontSize: 10, marginLeft: 6, color, fontWeight: 600 }}>
                              ● TURN
                            </span>
                          )}
                        </div>
                        <div style={{ fontSize: 11, color: '#9ca3af' }}>
                          {p.position === 0 ? 'At start' : `Cell ${p.position}`}
                          {p.name === state.winner && ' 🏆 WINNER'}
                        </div>
                      </div>
                      <div
                        style={{
                          background: `${color}22`,
                          color,
                          borderRadius: 6,
                          padding: '2px 8px',
                          fontSize: 14,
                          fontWeight: 800,
                          minWidth: 32,
                          textAlign: 'center',
                        }}
                      >
                        {p.position}
                      </div>
                    </motion.div>
                  );
                })}
              </div>
            </div>
          </Card>

          {/* Dice Roller */}
          {state.status === GameStatus.IN_PROGRESS && (
            <Card style={{ borderRadius: 14, border: '1px solid #e2e8f0' }}>
              <div style={{ padding: '16px', display: 'flex', flexDirection: 'column', alignItems: 'center' }}>
                <DiceRoller
                  value={state.lastRoll}
                  isRolling={isRolling}
                  disabled={isRolling || autoPlay || state.status !== GameStatus.IN_PROGRESS}
                  onRoll={handleRoll}
                  currentPlayer={currentPlayer?.name ?? ''}
                  playerColor={currentColor}
                />
              </div>
            </Card>
          )}

          {/* Active class callout */}
          <AnimatePresence>
            {state.activeClass && (
              <motion.div
                key={state.activeClass + String(state.events.length)}
                initial={{ opacity: 0, y: 8 }}
                animate={{ opacity: 1, y: 0 }}
                exit={{ opacity: 0, y: -8 }}
                style={{
                  background: '#fefce8',
                  border: '1.5px solid #fde047',
                  borderRadius: 10,
                  padding: '10px 14px',
                  fontSize: 12,
                  color: '#854d0e',
                  display: 'flex',
                  alignItems: 'center',
                  gap: 8,
                }}
              >
                <span style={{ fontSize: 15 }}>💡</span>
                <span>
                  <strong>{state.activeClass}</strong> class active — see LLD panel
                </span>
              </motion.div>
            )}
          </AnimatePresence>

          {/* Game Log */}
          <Card style={{ borderRadius: 14, border: '1px solid #e2e8f0', flex: 1 }}>
            <div style={{ padding: '14px 16px' }}>
              <div style={{ fontSize: 13, fontWeight: 800, color: '#1e293b', marginBottom: 10 }}>
                📜 Game Log
              </div>
              <GameLog events={state.events} />
            </div>
          </Card>
        </div>
      </div>
    </div>
  );
}
