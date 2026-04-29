import java.util.Scanner;

public class Question5 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("swap two digits without third digit");
        System.out.println("enter first digit");
        int a = scanner.nextInt();
        System.out.println("enter a second number");
        int b = scanner.nextInt();
        a = a * b;
        b = a / b;
        a = a / b;
        System.out.println("value of a after swap: " + a);
        System.out.println("value of b after swap: " + b);

    }
}
