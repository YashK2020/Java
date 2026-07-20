import java.util.Scanner;

public class NestedIF {
    public static void main(String[] args){
        int answer = 3;
        Scanner in = new Scanner(System.in);
        System.out.print("Guess the number in between 1 and 10 : ");
        String input = in.nextLine();
        int userguess = Integer.parseInt(input);
        if (userguess == answer){
            System.out.println("You guessed it right");
        }else{
           System.out.print("Sorry, your guess was");
           if (userguess > answer)
               System.out.print("too high");
           else {
               System.out.print("too low");
           }
        }

    }
}
