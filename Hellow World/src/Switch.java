import java.util.Scanner;

public class Switch {
    public static void main(String[] args){
        char grade;
        Scanner in = new Scanner(System.in);
        System.out.println("enter your points: ");
        int points = in.nextInt();
        //Switch statements
        switch(points){
            case 90:
                grade = 'A';
                break;
            case 80:
                    grade = 'B';
                    break;
            case 70:
                    grade = 'C';
                    break;
            default:
                grade = 'D';

        }
System.out.println("Your passed in garde: " + grade );
    }
}
