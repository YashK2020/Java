import java.util.Scanner;

public class IfElse {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("enter name ");
        String name = in.nextLine();
        if (name.equals("Yash")) {
            System.out.println("its my name");
        }else
            System.out.println("its not my name");
        }
}
