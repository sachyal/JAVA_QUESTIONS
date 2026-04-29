import java.util.Scanner;

public class Question10 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Reverse of a number");
        System.out.println("enter a number");
        int n = scanner.nextInt();
        int rev = 0;
        int i;
        for (i = n; i > 0; i = i / 10) {
            rev = rev * 10 + i % 10;

        }

        System.out.println("Reverse of a number: " + rev);
    }
}
