package StrategyPattern.Behaviour;

import StrategyPattern.Interface.Quackable;

public class QuackSound implements Quackable {

    @Override
    public void quack() {
        System.out.println("Quak");
    }
}
