import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args){

        // This is guess the number game made by Flassipa

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int number;
        int userNumber;

        number = random.nextInt(1,101);

        // For testing only
        //System.out.println(number);

        System.out.print("Write your guess of number between 1 and 100: ");
        userNumber = scanner.nextInt();

        if(userNumber == number){
            System.out.println("You guessed CORRECTLY! Congratulation!");
        } else if (userNumber > number) {
            System.out.println("Your number is higher.");
        } else {
            System.out.println("Your number is lower");
        }


        scanner.close();

    }
}
