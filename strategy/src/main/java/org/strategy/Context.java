package org.strategy;

public class Context {
    private Strategy strategy = new Strategy_Default();

    public void useStrategy() {
        System.out.println("............");
        strategy.strategyOperation();
        System.out.println("............");
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
}
