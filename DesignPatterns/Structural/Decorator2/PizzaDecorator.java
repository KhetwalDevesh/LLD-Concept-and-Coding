package DesignPatterns.Structural.Decorator2;

public class PizzaDecorator {
    public static void main(String[] args) {
        Pizza pizza = new PlainPizza();
        pizza = new Pepperoni(pizza);
        pizza = new Onion(pizza);
        System.out.println(pizza.getPizza());
    }
}

interface Pizza {
    String getPizza();
}

class PlainPizza implements Pizza {
    public String getPizza() {
        return "Plain Pizza. Cost = 100";
    }
}

abstract class Toppings implements Pizza {
    protected final Pizza pizza;

    Toppings(Pizza pizza) {
        this.pizza = pizza;
    }

    public String getPizza() {
        return pizza.getPizza();
    };
}

class Pepperoni extends Toppings {
    Pepperoni(Pizza pizza) {
        super(pizza);
    }

    public String getPizza() {
        return pizza.getPizza() + " with Pepperoni: 20";
    }
}

class Onion extends Toppings {
    Onion(Pizza pizza) {
        super(pizza);
    }

    public String getPizza() {
        return pizza.getPizza() + " with Onion: 30";
    }
}
