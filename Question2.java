import java.util.Scanner;

public class Question2 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("found profit or loss of a product");
        System.out.println("enter cost price ");
        int c = scanner.nextInt();
        System.out.println("enter selling price");
        int s = scanner.nextInt();
        if (s > c) {
            System.out.println("you got profit: ");
        } else if (c > s) {
            System.out.println("you got loss here");
        } else {
            System.out.println("no profit no loss");
        }

    }
}
