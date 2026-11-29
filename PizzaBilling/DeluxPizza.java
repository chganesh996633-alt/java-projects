public class DeluxPizza extends Pizza {
    public DeluxPizza(String Pizzatype) {
        super(Pizzatype);
        super.addExtraCheese();
        super.addExtraTopping();

    }
    public void forTakeAway(){

    }
}
