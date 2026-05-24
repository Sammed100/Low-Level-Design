package ToppingDecorator;

import Pizza.BasePizza;

public class ExtraCheeseTopping implements BaseToppingDecorator{
    public BasePizza basePizza;

    public ExtraCheeseTopping(BasePizza basePizza){
        this.basePizza = basePizza;
    }

    @Override
    public int cost() {
        return basePizza.cost() + 10;
    }
}
