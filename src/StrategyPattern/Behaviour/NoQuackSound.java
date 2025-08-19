package StrategyPattern.Behaviour;

import StrategyPattern.Interface.Quackable;

public class NoQuackSound implements Quackable {

    @Override
    public void quack(){
        System.out.println("I am silent");
    }
}
