package ch1;

import ch1.behavior.fly.FlyRocketPowered;
import ch1.ducks.Duck;
import ch1.ducks.MallardDuck;
import ch1.ducks.ModelDuck;

public class MiniDuckSimulator {
    public static void main(String[] args) {
        Duck mallard = new MallardDuck();
        mallard.performQuack();
        mallard.performFly();

        Duck model = new ModelDuck();
        model.performFly();
        model.setFlyBehavior(new FlyRocketPowered());
        model.performFly();
    }
}
