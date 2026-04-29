import java.util.Scanner;

public class Question6 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("rectangle area and perimeter");
        System.out.println("enter length");
        int l = scanner.nextInt();
        System.out.println("enter breadth");
        int b = scanner.nextInt();
        int a = l * b;
        int p = 2 * (l + b);
        System.out.println("Area of rectanle: " + a);
        System.out.println("Perimeter of rectangle: " + p);

    }
}
