import Pizza.BasePizza;
import Pizza.FarmHousePizza;
import Pizza.VeggiePizza;
import ToppingDecorator.ExtraCheeseTopping;
import ToppingDecorator.ExtraVeggieTopping;

public class Main {
    public static void main(String[] args) {
        BasePizza pizza1 = new ExtraVeggieTopping(new ExtraCheeseTopping(new VeggiePizza()));
        BasePizza pizza2 = new ExtraCheeseTopping(new ExtraCheeseTopping(new FarmHousePizza()));
        System.out.println("Pizza 1 cost : " + pizza1.cost());
        System.out.println("Pizza 2 cost : " + pizza2.cost());
    }
}