import java.util.Scanner;

public class Question11 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("max digit in a nmber");
        System.out.println("enter a number");
        int n = scanner.nextInt();
        int max = 0;
        int i;
        for (i = n; i > 0; i = i / 10) {
            int d = i % 10;
            if (d > max) {
                max = d;
            }

        }

        System.out.println("max digit in a number: " + max);
    }
}
