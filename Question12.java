import java.util.Scanner;

public class Question12 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sum of all digits in a number");
        System.out.println("enter a number");
        int n = scanner.nextInt();
        int sum = 0;
        int i;
        for (i = n; i > 0; i = i / 10) {
            int d = i % 10;
            sum = sum + d;

        }

        System.out.println("sum of digits in a number: " + sum);
    }
}
