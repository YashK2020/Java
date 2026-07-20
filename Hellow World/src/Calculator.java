import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        Scanner yash = new Scanner(System.in);
        System.out.println("Please enter num1 ");
        int num1 = yash.nextInt();
        System.out.println("Please enter num2 ");
        int num2 = yash.nextInt();
        System.out.println("Enter operation you want to do ( + - * /)");
        String operation = yash.next();
        int Result = 0 ;
        switch (operation){
            case "+":
                Result = (num1 + num2);
                break;
            case "-":
                Result = (num1 - num2);
                break;
            case "*":
                Result = (num1 * num2);
                break;
            case "/":
                Result = (num1 / num2);
                break;
        }
System.out.println("Result = " + Result);
    }
}
