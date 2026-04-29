import java.util.Scanner;

public class Question9 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("factorial of a given no.");
        System.out.println("enter a number");
        int n = scanner.nextInt();
        int i;
        int f = 1;

        int s = 0;
        for (i = 1; i <= n; i++) {
            f = f * i;

        }
        System.out.println("factorial of a give number " + f);
    }
}
