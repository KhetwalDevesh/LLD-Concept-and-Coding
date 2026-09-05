import { Board } from './models/Board';
import { BoardEntity } from './models/BoardEntity';
import { Dice } from './models/Dice';
import { Player } from './models/Player';
import { GameStatus } from './enums/GameStatus';

export type GameEventType = 'ROLL' | 'MOVE' | 'SNAKE' | 'LADDER' | 'WIN' | 'SKIP' | 'EXTRA_TURN';

export interface GameEvent {
  type: GameEventType;
  player: string;
  roll?: number;
  from?: number;
  to?: number;
  message: string;
  timestamp: number;
  activeClass?: string;
}

export class Game {
  private readonly board: Board;
  private readonly playersQueue: Player[];
  private currentPlayerIndex: number;
  private readonly dice: Dice;
  private _status: GameStatus;
  private _winner: Player | null;
  private readonly _events: GameEvent[];

  private constructor(board: Board, players: Player[], dice: Dice) {
    this.board = board;
    this.playersQueue = players;
    this.currentPlayerIndex = 0;
    this.dice = dice;
    this._status = GameStatus.NOT_STARTED;
    this._winner = null;
    this._events = [];
  }

  get status(): GameStatus { return this._status; }
  get winner(): Player | null { return this._winner; }
  get players(): Player[] { return [...this.playersQueue]; }
  get currentPlayer(): Player { return this.playersQueue[this.currentPlayerIndex]; }
  get currentPlayerIndex_(): number { return this.currentPlayerIndex; }
  get events(): GameEvent[] { return [...this._events]; }
  getBoard(): Board { return this.board; }

  startGame(): void {
    if (this.playersQueue.length < 2) throw new Error('At least 2 players required');
    this._status = GameStatus.IN_PROGRESS;
  }

  takeTurn(): GameEvent[] {
    if (this._status !== GameStatus.IN_PROGRESS) return [];

    const newEvents: GameEvent[] = [];
    const player = this.currentPlayer;
    const roll = this.dice.roll();

    newEvents.push({
      type: 'ROLL',
      player: player.getName(),
      roll,
      message: `${player.getName()} rolled a ${roll}`,
      timestamp: Date.now(),
      activeClass: 'Dice',
    });

    const currentPosition = player.getPosition();
    const nextPosition = currentPosition + roll;

    if (nextPosition > this.board.getSize()) {
      newEvents.push({
        type: 'SKIP',
        player: player.getName(),
        from: currentPosition,
        message: `${player.getName()} needs exactly ${this.board.getSize() - currentPosition} to win. Turn skipped!`,
        timestamp: Date.now(),
        activeClass: 'Board',
      });
      this.advanceTurn();
    } else if (nextPosition === this.board.getSize()) {
      player.setPosition(nextPosition);
      this._winner = player;
      this._status = GameStatus.FINISHED;
      newEvents.push({
        type: 'WIN',
        player: player.getName(),
        from: currentPosition,
        to: nextPosition,
        message: `🎉 ${player.getName()} reached ${this.board.getSize()} and WON!`,
        timestamp: Date.now(),
        activeClass: 'GameStatus',
      });
    } else {
      const finalPosition = this.board.getFinalPosition(nextPosition);

      if (finalPosition > nextPosition) {
        newEvents.push({
          type: 'LADDER',
          player: player.getName(),
          from: nextPosition,
          to: finalPosition,
          message: `🪜 ${player.getName()} climbed a ladder! ${nextPosition} → ${finalPosition}`,
          timestamp: Date.now(),
          activeClass: 'Ladder',
        });
      } else if (finalPosition < nextPosition) {
        newEvents.push({
          type: 'SNAKE',
          player: player.getName(),
          from: nextPosition,
          to: finalPosition,
          message: `🐍 ${player.getName()} got bitten! ${nextPosition} → ${finalPosition}`,
          timestamp: Date.now(),
          activeClass: 'Snake',
        });
      } else {
        newEvents.push({
          type: 'MOVE',
          player: player.getName(),
          from: currentPosition,
          to: finalPosition,
          message: `${player.getName()} moved from ${currentPosition} to ${finalPosition}`,
          timestamp: Date.now(),
          activeClass: 'Player',
        });
      }

      player.setPosition(finalPosition);

      if (roll === 6 && this._status === GameStatus.IN_PROGRESS) {
        newEvents.push({
          type: 'EXTRA_TURN',
          player: player.getName(),
          message: `✨ ${player.getName()} rolled 6 — bonus turn!`,
          timestamp: Date.now(),
          activeClass: 'Game',
        });
        // Don't advance — same player goes again
      } else {
        this.advanceTurn();
      }
    }

    this._events.push(...newEvents);
    return newEvents;
  }

  private advanceTurn(): void {
    this.currentPlayerIndex = (this.currentPlayerIndex + 1) % this.playersQueue.length;
  }

  // ─── Builder Pattern ───────────────────────────────────────────────────────
  static Builder = class {
    private _board: Board | null = null;
    private _players: Player[] = [];
    private _dice: Dice | null = null;

    setBoard(boardSize: number, entities: BoardEntity[]): this {
      this._board = new Board(boardSize, entities);
      return this;
    }

    setPlayers(playerNames: string[]): this {
      this._players = playerNames.map((name) => new Player(name));
      return this;
    }

    setDice(dice: Dice): this {
      this._dice = dice;
      return this;
    }

    build(): Game {
      if (!this._board || this._players.length === 0 || !this._dice) {
        throw new Error('Board, Players and Dice must all be set before build()');
      }
      return new Game(this._board, this._players, this._dice);
    }
  };
}
