package ch1.ducks;

import ch1.behavior.fly.FlyWithWings;
import ch1.behavior.quack.Quack;

public class RedheadDuck extends Duck {

    public RedheadDuck() {
        flyBehavior = new FlyWithWings();
        quackBehavior = new Quack();
    }
    @Override
    public void display() {
        System.out.println("Redhead Duck");
    }

}
