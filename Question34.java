import java.util.Scanner;

public class Question34 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("display all distinct characters in astring");
        String str;
        System.out.println("enter a string one");
        str = scanner.nextLine();
        int l1 = str.length();
        int i;
        System.out.println("string characters ");
        for (i = 0; i < l1; i++) {
            char ch = str.charAt(i);
            System.out.print((i + 1) + ":" + ch + " ");

        }

    }
}
