import java.util.Scanner;

public class Question39 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("sum of all ascii values in a string");
        String str;
        System.out.println("enter a String");
        str = scanner.nextLine();
        int l1 = str.length();
        int sum = 0;
        int i;
        for (i = 0; i < l1; i++) {
            char ch = str.charAt(i);
            int v = ch;
            sum = sum + v;

        }
        System.out.println("sum of ascii values of string: " + sum);

    }
}
