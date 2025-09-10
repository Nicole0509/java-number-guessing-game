import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static int guessedNumber;

    public static int generateRandomNumber() {  //returns random numbers from 1 to 100
        return (int) Math.floor(Math.random() * 100) + 1;
    }

    public static String isGuessTrue( int numberToBeGuessed, int numberGuessed) {
        if(numberToBeGuessed == numberGuessed){

            return "Congratulations! \nYou got it! \n" + numberToBeGuessed + " is the right guess!";
        }

        return inputGuess(numberToBeGuessed, numberGuessed);
    }

    public static String inputGuess(int numberToBeGuessed, int numberGuessed){

        if(numberToBeGuessed < numberGuessed){
            System.out.print("To High!\nGuess again: ");
        } else{
            System.out.print("To Low!\nGuess again: ");
        }

        guessedNumber = input.nextInt();
        return isGuessTrue( numberToBeGuessed, guessedNumber) ;
    }

    public static void main(String[] args) {

        int numberToBeGuessed = generateRandomNumber();

        System.out.println("Welcome to the NumberGuessing Game!\n");

        System.out.print("Guess a number between 1 and 100: ");

        guessedNumber = input.nextInt();

        System.out.println(numberToBeGuessed + " is guessed as " + guessedNumber);

        System.out.println(isGuessTrue(numberToBeGuessed, guessedNumber));

    }
}