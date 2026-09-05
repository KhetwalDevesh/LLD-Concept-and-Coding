import { useState } from 'react';
import { motion } from 'framer-motion';
import { Button, Card, Input } from 'animal-island-ui';
import { Snake } from '../lld/models/Snake';
import { Ladder } from '../lld/models/Ladder';
import { Dice } from '../lld/models/Dice';
import { Game } from '../lld/Game';

const DEFAULT_SNAKES: [number, number][] = [
  [99, 28],
  [85, 43],
  [64, 22],
  [56, 10],
  [40, 3],
];

const DEFAULT_LADDERS: [number, number][] = [
  [4, 25],
  [18, 60],
  [38, 76],
  [54, 92],
  [70, 89],
];

const PLAYER_EMOJIS = ['🔵', '🔴', '🟢', '🟣'];

interface Props {
  onStart: (game: Game) => void;
}

export default function GameSetup({ onStart }: Props) {
  const [playerNames, setPlayerNames] = useState(['Alice', 'Bob', '']);
  const [error, setError] = useState('');

  const activePlayers = playerNames.filter((n) => n.trim() !== '');

  const handleNameChange = (i: number, val: string) => {
    const next = [...playerNames];
    next[i] = val;
    setPlayerNames(next);
  };

  const handleAddPlayer = () => {
    if (playerNames.length < 4) setPlayerNames([...playerNames, '']);
  };

  const handleRemovePlayer = (i: number) => {
    setPlayerNames(playerNames.filter((_, idx) => idx !== i));
  };

  const handleStart = () => {
    const names = playerNames.map((n) => n.trim()).filter(Boolean);
    if (names.length < 2) {
      setError('Need at least 2 players!');
      return;
    }
    setError('');

    const snakes = DEFAULT_SNAKES.map(([s, e]) => new Snake(s, e));
    const ladders = DEFAULT_LADDERS.map(([s, e]) => new Ladder(s, e));

    const game = new Game.Builder()
      .setBoard(100, [...snakes, ...ladders])
      .setPlayers(names)
      .setDice(new Dice(1, 6))
      .build();

    game.startGame();
    onStart(game);
  };

  return (
    <div
      style={{
        minHeight: '100vh',
        background: 'linear-gradient(135deg, #ecfdf5 0%, #eff6ff 50%, #fdf4ff 100%)',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        padding: 24,
      }}
    >
      <motion.div
        initial={{ opacity: 0, y: 30 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.5 }}
        style={{ width: '100%', maxWidth: 520 }}
      >
        {/* Header */}
        <div style={{ textAlign: 'center', marginBottom: 32 }}>
          <motion.div
            animate={{ rotate: [0, 10, -10, 0] }}
            transition={{ repeat: Infinity, duration: 3, ease: 'easeInOut' }}
            style={{ fontSize: 64, marginBottom: 8 }}
          >
            🐍
          </motion.div>
          <h1 style={{ margin: 0, fontSize: 32, fontWeight: 900, color: '#1e293b', letterSpacing: -1 }}>
            Snake & Ladder
          </h1>
          <p style={{ margin: '6px 0 0', color: '#64748b', fontSize: 15 }}>
            LLD Interactive Playground
          </p>
          <div
            style={{
              marginTop: 10,
              display: 'inline-flex',
              gap: 6,
              background: '#f1f5f9',
              borderRadius: 20,
              padding: '4px 12px',
            }}
          >
            {['Builder', 'Abstract', 'Enum', 'Queue'].map((tag) => (
              <span
                key={tag}
                style={{
                  fontSize: 11,
                  fontWeight: 600,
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

        {/* Board Preview */}
        <Card color="app-green" style={{ marginBottom: 20, borderRadius: 16 }}>
          <div style={{ padding: '16px 20px' }}>
            <h3 style={{ margin: '0 0 12px', fontSize: 14, color: '#166534', fontWeight: 700 }}>
              🗺️ Board Config (10×10)
            </h3>
            <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: 12 }}>
              <div>
                <div style={{ fontSize: 12, fontWeight: 600, color: '#ef4444', marginBottom: 6 }}>
                  🐍 Snakes ({DEFAULT_SNAKES.length})
                </div>
                {DEFAULT_SNAKES.map(([h, t]) => (
                  <div key={h} style={{ fontSize: 12, color: '#6b7280', padding: '1px 0' }}>
                    {h} → {t}
                  </div>
                ))}
              </div>
              <div>
                <div style={{ fontSize: 12, fontWeight: 600, color: '#92400e', marginBottom: 6 }}>
                  🪜 Ladders ({DEFAULT_LADDERS.length})
                </div>
                {DEFAULT_LADDERS.map(([b, t]) => (
                  <div key={b} style={{ fontSize: 12, color: '#6b7280', padding: '1px 0' }}>
                    {b} → {t}
                  </div>
                ))}
              </div>
            </div>
          </div>
        </Card>

        {/* Players */}
        <Card style={{ marginBottom: 20, borderRadius: 16 }}>
          <div style={{ padding: '16px 20px' }}>
            <h3 style={{ margin: '0 0 12px', fontSize: 14, color: '#1e293b', fontWeight: 700 }}>
              👥 Players
            </h3>
            <div style={{ display: 'flex', flexDirection: 'column', gap: 10 }}>
              {playerNames.map((name, i) => (
                <motion.div
                  key={i}
                  initial={{ opacity: 0, x: -10 }}
                  animate={{ opacity: 1, x: 0 }}
                  style={{ display: 'flex', alignItems: 'center', gap: 10 }}
                >
                  <span style={{ fontSize: 20, width: 28 }}>{PLAYER_EMOJIS[i]}</span>
                  <Input
                    value={name}
                    onChange={(e) => handleNameChange(i, e.target.value)}
                    placeholder={`Player ${i + 1} name`}
                    style={{ flex: 1, borderRadius: 8 }}
                    maxLength={16}
                  />
                  {playerNames.length > 2 && (
                    <Button
                      type="text"
                      danger
                      onClick={() => handleRemovePlayer(i)}
                      style={{ padding: '0 8px', minWidth: 32 }}
                    >
                      ✕
                    </Button>
                  )}
                </motion.div>
              ))}
            </div>
            {playerNames.length < 4 && (
              <Button
                type="dashed"
                block
                onClick={handleAddPlayer}
                style={{ marginTop: 12, borderRadius: 8 }}
              >
                + Add Player
              </Button>
            )}
          </div>
        </Card>

        {/* Builder pattern note */}
        <Card color="purple" style={{ marginBottom: 20, borderRadius: 16 }}>
          <div style={{ padding: '12px 16px' }}>
            <div style={{ fontSize: 12, fontWeight: 700, color: '#7c3aed', marginBottom: 4 }}>
              🏗️ Builder Pattern
            </div>
            <code style={{ fontSize: 11, color: '#4c1d95', lineHeight: 1.8, display: 'block' }}>
              {`new Game.Builder()\n  .setBoard(100, [...snakes, ...ladders])\n  .setPlayers(["Alice", "Bob"])\n  .setDice(new Dice(1, 6))\n  .build()`}
            </code>
          </div>
        </Card>

        {error && (
          <motion.div
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            style={{
              background: '#fff1f2',
              border: '1px solid #fecdd3',
              borderRadius: 8,
              padding: '10px 14px',
              color: '#be123c',
              fontSize: 13,
              marginBottom: 16,
            }}
          >
            ⚠️ {error}
          </motion.div>
        )}

        <Button
          type="primary"
          block
          size="large"
          onClick={handleStart}
          style={{
            borderRadius: 14,
            height: 54,
            fontSize: 17,
            fontWeight: 800,
            background: 'linear-gradient(135deg, #6366f1, #8b5cf6)',
            border: 'none',
            boxShadow: '0 6px 20px rgba(99,102,241,0.4)',
          }}
        >
          🚀 Start Game ({activePlayers.length} players)
        </Button>

        <p style={{ textAlign: 'center', fontSize: 12, color: '#94a3b8', marginTop: 12 }}>
          Powered by the AwesomeLLD pattern from this repo
        </p>
      </motion.div>
    </div>
  );
}
