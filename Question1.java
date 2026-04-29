import java.util.Scanner;

public class Question1 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("To check a no. is odd or even");
        System.out.print("enter a number : ");
        int a = scanner.nextInt();
        if (a % 2 == 0) {
            System.out.println("number is even: " + a);
        } else {

            System.out.print("number is odd: " + a);
        }

    }
}
