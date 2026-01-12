package org.strategy;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        System.out.println("Program Starting ...");
        Context context = new Context();
//        context.useStrategy();
//        context.setStrategy(new Strategy_1());
//        context.useStrategy();
//        context.setStrategy(new Strategy_2());
//        context.useStrategy();
//        context.setStrategy(new Strategy_3());
//        context.useStrategy();
        Scanner scanner = new Scanner(System.in);
        Map<String, Strategy> strategies = new HashMap<>();
        Strategy strategy;
        System.out.println("Strategy Number: ");
        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            strategy = strategies.get(line);
            if (strategy == null) {
                System.out.println("Object not found. Create new Strategy Object Impl: " + line);
                strategy = (Strategy) Class.forName("org.strategy.Strategy_" + line).getConstructor().newInstance();
                strategies.put(line, strategy);
            }
            context.setStrategy(strategy);
            context.useStrategy();
            System.out.println("Strategy Number: ");
        }
    }
}