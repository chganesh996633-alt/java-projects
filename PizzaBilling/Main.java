import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Welcome to the Pizza!");
        System.out.println("Which pizza would you like to take?");
        System.out.println("Enter pizza (or) DeluxPizza");
        String Pizza=in.nextLine();
        in.nextLine();

        System.out.println("please tell me Which pizza do you Want (Veg pizza) or (Non-Veg pizza) !");
        System.out.println("Enter veg  (or) non-veg :");
        Pizza pizza=new Pizza(in.next());
            DeluxPizza dp=new DeluxPizza(in.next());


        pizza.addExtraCheese();
        pizza.addExtraTopping();
        pizza.addBackPack();
        pizza.getTotalPrice();
    }
}
