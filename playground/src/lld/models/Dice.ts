export class Dice {
  private readonly minValue: number;
  private readonly maxValue: number;

  constructor(minValue: number = 1, maxValue: number = 6) {
    this.minValue = minValue;
    this.maxValue = maxValue;
  }

  roll(): number {
    return Math.floor(Math.random() * (this.maxValue - this.minValue + 1)) + this.minValue;
  }

  getMin(): number { return this.minValue; }
  getMax(): number { return this.maxValue; }
}
