public class Pizza {
    private int price;
    private final int extraCheesePrice=100;
    private final int extraToppingPrice=150;
    private final int backPackPrice=20;
    private int totalPrice;
    private boolean isExtraCheese=false;
    private boolean isExtraTopping=false;
    private boolean isTakeAway=false;
    private String pizzaType;
    Pizza( String pizzaType ) {
        this.pizzaType= pizzaType;
        if(pizzaType.equalsIgnoreCase("Veg")){
            this.price = 300;
        }
        else{
            this.price = 400;
        }
        totalPrice = this.price;

    }
    public void addExtraCheese( ) {
      isExtraCheese=true;
        totalPrice= totalPrice + this.extraCheesePrice;
    }
    public void addExtraTopping( ) {
        isExtraTopping=true;

        totalPrice =  totalPrice + this.extraToppingPrice;

    }
    public void addBackPack( ) {
        isTakeAway=true;

        totalPrice = totalPrice + this.backPackPrice;
    }
    public void getTotalPrice(){

        String bill="";
        System.out.println("Pizza :"+this.price);



        if(isExtraCheese){
            bill+="Extra Cheese is added : "+this.extraCheesePrice+"\n";
        }
        if(isExtraTopping){
            bill+="Extra Topping is added : "+this.extraToppingPrice+"\n";
        }
        if(isTakeAway){
            bill+="Take Away  : "+this.backPackPrice+"\n";
        }
        bill+="Bill :"+totalPrice+"\n";
        System.out.println(bill);

    }
}
