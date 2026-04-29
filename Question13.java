import java.util.Scanner;

public class Question13 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("number is armstrong or palindrome");
        System.out.println("enter a number");
        int n = scanner.nextInt();
        int d = 0;
        int p = 0;

        int arm = 0;

        int i;
        for (i = n; i > 0; i = i / 10) {
            d = d * 10 + i % 10;
            p = p + 1;

        }
        for (i = n; i > 0; i = i / 10) {
            int l = i % 10;
            int j;
            int arms = 1;
            for (j = 1; j <= p; j++) {
                arms = arms * l;

            }
            arm = arm + arms;
        }
        if (d == n) {
            System.out.println("number is palindrome: " + n);
        }

        if (arm == n) {
            System.out.println("number is armsstrong number: " + n);
        } else {
            System.out.println("number is neither armsstrong or palindrome: " + n);
        }

    }
}
