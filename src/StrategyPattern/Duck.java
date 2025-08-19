package StrategyPattern;

import StrategyPattern.Interface.Flyable;
import StrategyPattern.Interface.Quackable;

public abstract class Duck {

    Flyable flyBehavior;
    Quackable quackBehavior;

    public void sleep(){
        System.out.println("Sleeping");
    }

    public void performFly(){
        flyBehavior.fly();
    }

    public void performQuack(){
        quackBehavior.quack();
    }

    public void setFlyBehavior(Flyable flyBehavior) {
        this.flyBehavior = flyBehavior;
    }

    public void setQuackBehavior(Quackable quackBehavior) {
        this.quackBehavior = quackBehavior;
    }

    public abstract void display();
}
