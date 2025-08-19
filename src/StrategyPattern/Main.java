package StrategyPattern;

import StrategyPattern.Behaviour.FlyWithSuperPower;

public class Main {

    public static void main(String[] args) {
        System.out.println("Main");

        RiverDuck riverDuck = new RiverDuck();
        MallardDuck mallardDuck = new MallardDuck();

        riverDuck.performFly();
        riverDuck.performQuack();

        mallardDuck.performFly();
        mallardDuck.performQuack();

        riverDuck.setFlyBehavior(new FlyWithSuperPower());
        riverDuck.performFly();
    }
}