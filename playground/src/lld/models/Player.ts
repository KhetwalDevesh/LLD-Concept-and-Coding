export class Player {
  private readonly _name: string;
  private _position: number;

  constructor(name: string) {
    this._name = name;
    this._position = 0;
  }

  getName(): string {
    return this._name;
  }

  getPosition(): number {
    return this._position;
  }

  setPosition(position: number): void {
    this._position = position;
  }
}
