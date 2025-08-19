package StrategyPattern;

import StrategyPattern.Behaviour.FlyWithWings;
import StrategyPattern.Behaviour.QuackSound;

public class RiverDuck extends Duck {

    public RiverDuck() {
        flyBehavior = new FlyWithWings();
        quackBehavior = new QuackSound();
    }

    public void display() {
        System.out.println("Displaying River Duck");
    }

}
