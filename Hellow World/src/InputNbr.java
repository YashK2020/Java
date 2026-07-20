import java.util.Scanner;

public class InputNbr {
    public static void main(String[] args){

        Scanner in = new Scanner(System.in);
        System.out.print("Enter your nbr? ");
        int UserInput = in.nextInt();
        System.out.print("Hello, " + UserInput);

        in.close();
    }
}
