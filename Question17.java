import java.util.Scanner;

public class Question17 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("print number in words");
        System.out.println("enter number: ");
        int n = scanner.nextInt();
        int i;
        int c = 0;
        for (i = n; i > 0; i = i / 10) {
            c = c * 10 + i % 10;

        }
        int w = 0;
        for (i = c; i > 0; i = i / 10) {
            w = i % 10;
            if (w == 0) {
                System.out.print("zero" + " ");
            } else if (w == 1) {
                System.out.print("one" + " ");
            } else if (w == 2) {
                System.out.print("two" + " ");
            } else if (w == 3) {
                System.out.print("three" + " ");
            } else if (w == 4) {
                System.out.print("four" + " ");
            } else if (w == 5) {
                System.out.print("five" + " ");
            } else if (w == 6) {
                System.out.print("six" + " ");
            } else if (w == 7) {
                System.out.print("seven" + " ");
            } else if (w == 8) {
                System.out.print("eight" + " ");
            } else if (w == 9) {
                System.out.print("nine" + " ");
            }

        }

    }

}
