package DesignPatterns.Structural.Adapter2;

// adaptee
class AmericanScale {
    double weightInPounds;

    protected AmericanScale(double w) {
        this.weightInPounds = w;
    }

    double getWeightInPounds() {
        return this.weightInPounds;
    };
}

// adapter
class PoundToKgAdapter {
    AmericanScale scale;

    PoundToKgAdapter(AmericanScale scale) {
        this.scale = scale;
    }

    public double getWeightInKg() {
        return scale.getWeightInPounds() * 0.453592;
    }
}

public class Main {
    public static void main(String[] args) {
        AmericanScale poundScale = new AmericanScale(200);
        PoundToKgAdapter weightInKg = new PoundToKgAdapter(poundScale);
        System.out.println(weightInKg.getWeightInKg());
    }
}
