import java.util.Random;
import java.util.Scanner;

public class GuessNumber{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int attempt = 0;
         int ai = r.nextInt(1,101);
        while(attempt < 3){
        System.out.print("Guess a number between (1-100): ");
        int user = sc.nextInt();
        if(user == ai){
            System.out.println("You Guess the right number");
            break;
        }
        else if(user<ai){
            System.out.println("You Guess Low");
        }
        else {
            System.out.println("You Guess High");
        }
        attempt++;
        }
        System.out.println("The computer number is: "+ai);
        System.out.println("Please try again");
    }
}