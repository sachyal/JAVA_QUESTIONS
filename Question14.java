import java.util.Scanner;

public class Question14 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" sum of factorial 1 to 5");
        int i;
        int sum = 0;

        for (i = 1; i <= 5; i++) {
            int f = 1;
            int j;
            for (j = i; j > 0; j--) {
                f = f * j;

            }
            sum = sum + f;

        }
        System.out.println(" sum of factorial number " + sum);
    }
}
