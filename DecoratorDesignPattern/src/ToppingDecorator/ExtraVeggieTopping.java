package ToppingDecorator;

import Pizza.BasePizza;

public class ExtraVeggieTopping implements BaseToppingDecorator{
    public BasePizza basePizza;

    public ExtraVeggieTopping(BasePizza basePizza){
        this.basePizza = basePizza;
    }

    @Override
    public int cost() {
        return basePizza.cost() + 20;
    }
}
