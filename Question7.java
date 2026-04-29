import java.util.Scanner;

public class Question7 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("single digit number in words");
        System.out.println("enter a digit number");
        int n = scanner.nextInt();
        if (n == 0) {
            System.out.println("zero: " + n);
        } else if (n == 1) {
            System.out.println("one: " + n);
        } else if (n == 2) {
            System.out.println("two: " + n);
        } else if (n == 3) {
            System.out.println("three: " + n);
        } else if (n == 4) {
            System.out.println("four: " + n);
        } else if (n == 5) {
            System.out.println("five: " + n);
        } else if (n == 6) {
            System.out.println("six: " + n);
        } else if (n == 7) {
            System.out.println("seven: " + n);
        } else if (n == 8) {
            System.out.println("eight: " + n);
        } else if (n == 9) {
            System.out.println("nine: " + n);
        } else {
            System.out.println("sorry no man onl single digit number is allowed");
        }

    }
}
