export abstract class BoardEntity {
  private readonly _start: number;
  private readonly _end: number;

  constructor(start: number, end: number) {
    this._start = start;
    this._end = end;
  }

  getStart(): number {
    return this._start;
  }

  getEnd(): number {
    return this._end;
  }
}
