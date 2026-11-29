
import java.util.*;
public class NumberGuess {
    public static void Gussing_Numbers(){
    System.out.print("Enter the Number of the Guessess : ");
    Scanner in=new Scanner(System.in);
    int k=in.nextInt();
    
    
        Random random=new Random();
        System.out.println("You hava the "+ k +" Guessess ! ");
        for(int i=1; i<=k;i++){
        System.out.print("Guess the any number in the range from 0 to 10 : ");
        int Guessed_Number=in.nextInt();
        System.out.println(Guessed_Number);
        int Random_Number=random.nextInt(10);
        if(Guessed_Number==Random_Number){
            System.out.println("Wow  ! Your guesses the right Number ! ");
            return;
            
        }
        else if(Guessed_Number>=Random_Number){
            System.out.println("Please can you Guess lesser than "+Guessed_Number+ "!");

        }
        else{
            System.out.println("Please can you Guess the higher than "+Guessed_Number+"number again  !");

        }
    }
    System.out.println("Please Try again ! ");
    return;
}
        public static void main(String[] args){
            Gussing_Numbers();
          //  System.err.print("There is an error occued in the code !");


        
        }




    }

