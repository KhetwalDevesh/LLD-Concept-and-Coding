import { useEffect, useRef } from 'react';
import { motion, AnimatePresence } from 'framer-motion';
import type { GameEvent } from '../lld/Game';

const EVENT_STYLES: Record<string, { bg: string; border: string; icon: string }> = {
  ROLL:       { bg: '#f0f9ff', border: '#bae6fd', icon: '🎲' },
  MOVE:       { bg: '#f0fdf4', border: '#bbf7d0', icon: '👟' },
  SNAKE:      { bg: '#fff1f2', border: '#fecdd3', icon: '🐍' },
  LADDER:     { bg: '#fefce8', border: '#fef08a', icon: '🪜' },
  WIN:        { bg: '#fdf4ff', border: '#e9d5ff', icon: '🏆' },
  SKIP:       { bg: '#f9fafb', border: '#e5e7eb', icon: '⏭️' },
  EXTRA_TURN: { bg: '#fff7ed', border: '#fed7aa', icon: '✨' },
};

interface Props {
  events: GameEvent[];
}

export default function GameLog({ events }: Props) {
  const bottomRef = useRef<HTMLDivElement>(null);

  useEffect(() => {
    bottomRef.current?.scrollIntoView({ behavior: 'smooth' });
  }, [events.length]);

  if (events.length === 0) {
    return (
      <div
        style={{
          height: 260,
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'center',
          color: '#9ca3af',
          fontStyle: 'italic',
          fontSize: 14,
        }}
      >
        Events will appear here…
      </div>
    );
  }

  return (
    <div
      style={{
        height: 260,
        overflowY: 'auto',
        display: 'flex',
        flexDirection: 'column',
        gap: 6,
        paddingRight: 4,
      }}
    >
      <AnimatePresence initial={false}>
        {events.map((evt, i) => {
          const style = EVENT_STYLES[evt.type] || EVENT_STYLES.MOVE;
          return (
            <motion.div
              key={`${evt.timestamp}-${i}`}
              initial={{ opacity: 0, x: 20, height: 0 }}
              animate={{ opacity: 1, x: 0, height: 'auto' }}
              exit={{ opacity: 0, height: 0 }}
              transition={{ duration: 0.25 }}
              style={{
                background: style.bg,
                border: `1px solid ${style.border}`,
                borderRadius: 8,
                padding: '6px 10px',
                display: 'flex',
                alignItems: 'flex-start',
                gap: 8,
                flexShrink: 0,
              }}
            >
              <span style={{ fontSize: 14, lineHeight: 1.4 }}>{style.icon}</span>
              <span style={{ fontSize: 12, color: '#374151', lineHeight: 1.4, flex: 1 }}>
                {evt.message}
              </span>
            </motion.div>
          );
        })}
      </AnimatePresence>
      <div ref={bottomRef} />
    </div>
  );
}
