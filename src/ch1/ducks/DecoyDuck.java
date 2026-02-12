package ch1.ducks;

import ch1.behavior.fly.FlyNoWay;
import ch1.behavior.quack.MuteQuack;

public class DecoyDuck extends Duck {

    public DecoyDuck() {
        quackBehavior = new MuteQuack();
        flyBehavior = new FlyNoWay();
    }

    @Override
    public void display() {
        System.out.println("Decoy Duck");
    }
}
