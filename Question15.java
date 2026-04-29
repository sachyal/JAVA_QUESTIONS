import java.util.Scanner;

public class Question15 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sum of palindrome number b/w 100 to 300");
        int i;
        int sum = 0;
        for (i = 100; i <= 300; i++) {
            int p = 0;
            for (int j = i; j > 0; j = j / 10) {
                p = p * 10 + j % 10;

            }
            if (p == i) {
                sum = sum + p;
            }
        }
        System.out.println("sum of palindrome b/w 100 to 300 is: " + sum);

    }
}
