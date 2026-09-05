package DesignPatterns.Creational.Builder2;

public class Pizza {
    private final String size;
    private final boolean cheese;
    private final boolean pepperoni;
    private final boolean mushroom;

    private Pizza(Builder b) {
        this.size = b.size;
        this.cheese = b.cheese;
        this.pepperoni = b.pepperoni;
        this.mushroom = b.mushroom;
    }

    public String getSize() {
        return size;
    }

    @Override
    public String toString() {
        return "Pizza: size + " + size + " cheese: " + cheese + ", pepperoni: " + pepperoni + ", mushroom: " + mushroom;
    }

    private static class Builder {
        private final String size;
        private boolean cheese;
        private boolean pepperoni;
        private boolean mushroom;

        Builder(String size) {
            this.size = size;
        }

        public Builder cheese(boolean v) {
            this.cheese = v;
            return this;
        }

        public Builder pepperoni(boolean v) {
            this.pepperoni = v;
            return this;
        }

        public Builder mushroom(boolean v) {
            this.mushroom = v;
            return this;
        }

        public Pizza build() {
            if (size == null || size.isBlank()) {
                throw new IllegalStateException("size is required");
            }
            return new Pizza(this);
        }
    }

    public static void main(String[] args) {
        Pizza pizza = new Pizza.Builder("Large").cheese(true).mushroom(true).build();
        System.out.println(pizza);
    }
}
