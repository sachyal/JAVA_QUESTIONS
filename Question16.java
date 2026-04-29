import java.util.Scanner;

public class Question16 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("display prime number b/w 1 to 100");
        int i;
        System.out.print(1 + "");
        for (i = 2; i <= 100; i++) {
            boolean isprime = true;
            int j;
            for (j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    isprime = false;
                    break;

                }

            }
            if (isprime) {
                System.out.print(i + " ");
            }
        }

    }
}
