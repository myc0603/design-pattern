package ch1.ducks;

import ch1.behavior.fly.FlyNoWay;
import ch1.behavior.quack.MuteQuack;

public class RubberDuck extends Duck {

    public RubberDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new MuteQuack();
    }

    @Override
    public void display() {
        System.out.println("Rubber Duck");
    }
}
