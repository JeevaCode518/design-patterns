package StrategyPattern.Behaviour;

import StrategyPattern.Interface.Flyable;

public class FlyWithWings implements Flyable {
    @Override
    public void fly(){
        System.out.println("I am flying with wings");
    }
}
