import java.util.Scanner;

/*
import java.util.Scanner;

//program for guess the number with nested if
public class NestedIF2 {
    public static void main(String[] args){
        int answer = 3;
        Scanner in = new Scanner(System.in);
        System.out.println("Guess the number between 1 and 10 : ");
        int userguess = in.nextInt();
        //String input = in.nextLine();
        //int userguess = Integer.parseInt(input);
        if (userguess == answer) {
            System.out.print("You guessed it right");
        } else {
            System.out.println("Your guess is ");
            if (userguess > answer) {
                System.out.println("too high");
            }
            else {
                System.out.println("too low");

            }
        }

    }
}
*/
public class NestedIF2{
    public static void main(String[] args){
        int answer = 3;
        Scanner in = new Scanner(System.in);
        System.out.println("Guess th nbr between 1 and 10 : ");
        int Guess = in.nextInt();
        if (Guess == answer) {
            System.out.print("You guess is right");
        } else
            System.out.print("Your guess is ");
            if (Guess > answer){
                System.out.print("too high");
            } else {
                System.out.print("too low");
            }

        }

}



