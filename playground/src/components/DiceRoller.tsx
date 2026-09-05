import { motion, AnimatePresence } from 'framer-motion';
import { Button } from 'animal-island-ui';

const DOT_POSITIONS: Record<number, [number, number][]> = {
  1: [[50, 50]],
  2: [[25, 25], [75, 75]],
  3: [[25, 25], [50, 50], [75, 75]],
  4: [[25, 25], [75, 25], [25, 75], [75, 75]],
  5: [[25, 25], [75, 25], [50, 50], [25, 75], [75, 75]],
  6: [[25, 20], [75, 20], [25, 50], [75, 50], [25, 80], [75, 80]],
};

interface Props {
  value: number | null;
  isRolling: boolean;
  disabled: boolean;
  onRoll: () => void;
  currentPlayer: string;
  playerColor: string;
}

export default function DiceRoller({ value, isRolling, disabled, onRoll, currentPlayer, playerColor }: Props) {
  const displayValue = isRolling ? Math.ceil(Math.random() * 6) : (value ?? 1);
  const dots = DOT_POSITIONS[displayValue] || DOT_POSITIONS[1];

  return (
    <div style={{ display: 'flex', flexDirection: 'column', alignItems: 'center', gap: 16 }}>
      <div
        style={{
          display: 'flex',
          alignItems: 'center',
          gap: 8,
          background: `${playerColor}22`,
          border: `2px solid ${playerColor}`,
          borderRadius: 12,
          padding: '8px 16px',
        }}
      >
        <span style={{ fontSize: 16, fontWeight: 700, color: playerColor }}>
          {currentPlayer}'s turn
        </span>
      </div>

      <AnimatePresence mode="wait">
        <motion.div
          key={isRolling ? 'rolling' : String(value)}
          style={{
            width: 90,
            height: 90,
            background: 'white',
            borderRadius: 18,
            boxShadow: '0 4px 20px rgba(0,0,0,0.15), inset 0 1px 0 rgba(255,255,255,0.8)',
            border: '2px solid #e5e7eb',
            position: 'relative',
            cursor: disabled ? 'default' : 'pointer',
          }}
          animate={
            isRolling
              ? { rotate: [0, 15, -15, 10, -10, 5, -5, 0], scale: [1, 1.1, 0.9, 1.05, 0.95, 1] }
              : { rotate: 0, scale: 1 }
          }
          transition={
            isRolling
              ? { duration: 0.6, repeat: Infinity, repeatType: 'loop' }
              : { duration: 0.3 }
          }
        >
          <svg width="90" height="90" viewBox="0 0 100 100">
            {dots.map(([cx, cy], i) => (
              <circle key={i} cx={cx} cy={cy} r={7} fill="#1e293b" />
            ))}
          </svg>
        </motion.div>
      </AnimatePresence>

      {value && !isRolling && (
        <motion.div
          initial={{ opacity: 0, y: -10 }}
          animate={{ opacity: 1, y: 0 }}
          style={{
            fontSize: 13,
            color: '#6b7280',
            fontWeight: 600,
          }}
        >
          Rolled: <span style={{ color: '#1e293b', fontSize: 16 }}>{value}</span>
        </motion.div>
      )}

      <Button
        type="primary"
        size="large"
        disabled={disabled}
        loading={isRolling}
        onClick={onRoll}
        style={{
          background: disabled ? '#9ca3af' : playerColor,
          border: 'none',
          borderRadius: 12,
          fontSize: 15,
          fontWeight: 700,
          padding: '10px 32px',
          height: 'auto',
          boxShadow: disabled ? 'none' : `0 4px 15px ${playerColor}66`,
        }}
      >
        {isRolling ? 'Rolling…' : '🎲 Roll Dice'}
      </Button>
    </div>
  );
}
