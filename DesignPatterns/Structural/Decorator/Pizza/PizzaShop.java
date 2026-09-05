package DesignPatterns.Structural.Decorator.Pizza;

import java.math.BigDecimal;

interface BasePizza {
    String getDescription();  // 'public' is redundant in interfaces
    BigDecimal getCost();     // BigDecimal for precise money calculations
}

class PlainPizza implements BasePizza {
    @Override
    public String getDescription() {
        return "Plain Pizza";
    }

    @Override
    public BigDecimal getCost() {
        return new BigDecimal("200.00");  // Use String constructor for precision
    }
}

class Margheritta implements BasePizza {
    @Override
    public String getDescription() {
        return "Margheritta Pizza";
    }

    @Override
    public BigDecimal getCost() {
        return new BigDecimal("300.00");
    }
}

class Farmhouse implements BasePizza {
    @Override
    public String getDescription() {
        return "Farmhouse Pizza";
    }

    @Override
    public BigDecimal getCost() {
        return new BigDecimal("400.00");
    }
}

abstract class ToppingDecorator implements BasePizza {
    private final BasePizza pizza;  // private: encapsulation, final: immutability

    ToppingDecorator(BasePizza pizza) {
        this.pizza = pizza;
    }

    // Protected getter: subclasses can access, but outside classes cannot
    protected BasePizza getPizza() {
        return pizza;
    }
}

class ExtraCheeseTopping extends ToppingDecorator {
    private static final BigDecimal TOPPING_COST = new BigDecimal("20.00");

    public ExtraCheeseTopping(BasePizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return getPizza().getDescription() + " + Extra Cheese Topping";
    }

    @Override
    public BigDecimal getCost() {
        return getPizza().getCost().add(TOPPING_COST);  // BigDecimal uses .add()
    }
}

class VeggiesTopping extends ToppingDecorator {
    private static final BigDecimal TOPPING_COST = new BigDecimal("30.00");

    public VeggiesTopping(BasePizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return getPizza().getDescription() + " + Veggies Topping";
    }

    @Override
    public BigDecimal getCost() {
        return getPizza().getCost().add(TOPPING_COST);
    }
}

public class PizzaShop {
    public static void main(String[] args) {
        BasePizza plainPizza = new PlainPizza();

        System.out.println(plainPizza.getDescription());
        System.out.println(plainPizza.getCost());

        BasePizza plainExtraCheesePizza = new ExtraCheeseTopping(new PlainPizza());
        System.out.println(plainExtraCheesePizza.getDescription());
        System.out.println(plainExtraCheesePizza.getCost());

        BasePizza plainExtraCheeseVeggiePizza = new VeggiesTopping(plainExtraCheesePizza);
        System.out.println(plainExtraCheeseVeggiePizza.getDescription());
        System.out.println(plainExtraCheeseVeggiePizza.getCost());
    }
}
