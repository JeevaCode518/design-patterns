package StrategyPattern;

import StrategyPattern.Behaviour.FlyWithWings;
import StrategyPattern.Behaviour.NoQuackSound;

public class DecoyDuck extends Duck {

    public DecoyDuck() {
        flyBehavior = new FlyWithWings();
        quackBehavior = new NoQuackSound();
    }

    //Decoy duck cannot fly/quack so didn't implement
    public void display(){
        System.out.println("I am decoy duck");
    }
}
