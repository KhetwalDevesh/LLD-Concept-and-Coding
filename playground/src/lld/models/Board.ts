import { BoardEntity } from './BoardEntity';

export class Board {
  private readonly _size: number;
  private readonly snakesAndLadders: Map<number, number>;

  constructor(size: number, entities: BoardEntity[]) {
    this._size = size;
    this.snakesAndLadders = new Map();
    for (const entity of entities) {
      this.snakesAndLadders.set(entity.getStart(), entity.getEnd());
    }
  }

  getSize(): number {
    return this._size;
  }

  getFinalPosition(position: number): number {
    return this.snakesAndLadders.get(position) ?? position;
  }

  getSnakesAndLadders(): Map<number, number> {
    return this.snakesAndLadders;
  }
}
