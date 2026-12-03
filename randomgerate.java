package Ascentlabsjava1;
import java.util.Random;
import java.util.Scanner;

public class randomgerate {
    public static void main(String[] args) {
    Random random  = new Random();
    Scanner Sc = new Scanner(System.in);
    int SecretNumber = random.nextInt(100)+1;
    int guess  = 0;
    int attempts = 0;
    System.out.println("Thinking a no between no from 1 to 100");
    while (guess!=SecretNumber) {
        System.out.println("Enter your guess:");
        guess = Sc.nextInt();
        attempts++;
        if(guess>SecretNumber){
            System.out.println("Too High");
        }
        else if(guess<SecretNumber){
            System.out.println("Too Low");
        }
        else{
            System.out.println("Correct in no of attempts"+attempts);
        }
    }
Sc.close();
    }

}
