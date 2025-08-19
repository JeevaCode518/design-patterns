package StrategyPattern;

import StrategyPattern.Behaviour.FlyWithSuperPower;
import StrategyPattern.Behaviour.NoQuackSound;

public class MallardDuck extends Duck {

    public MallardDuck() {
        flyBehavior = new FlyWithSuperPower();
        quackBehavior = new NoQuackSound();
    }

    public void display(){
        System.out.println("Displaying Mallard");
    }
}