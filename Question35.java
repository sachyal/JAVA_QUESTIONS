import java.util.Scanner;

public class Question35 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("display string characters in increasing order with new line");
        String str;
        System.out.println("enter a string one");
        str = scanner.nextLine();
        int l1 = str.length();
        int i;
        for (i = 0; i < l1; i++) {

            for (int j = 0; j <= i; j++) {
                char ch = str.charAt(j);
                System.out.print(ch);
            }
            System.out.println();

        }

    }
}
