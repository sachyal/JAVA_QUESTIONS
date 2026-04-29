import java.util.Scanner;

public class Question8 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sum of even numbers b/w 1 to 100");
        int i;
        int s = 0;
        for (i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                s = s + i;

            }
        }
        System.out.println("sum of even numbers: " + s);
    }
}
