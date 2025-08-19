package StrategyPattern;

import StrategyPattern.Behaviour.FlyWithWings;
import StrategyPattern.Behaviour.QuackSound;

public class RubberDuck extends Duck {

    public RubberDuck() {
        flyBehavior = new FlyWithWings();
        quackBehavior = new QuackSound();

    }

    @Override
    public void display() {
        System.out.println("Displaying RubberDuck");
    }
}