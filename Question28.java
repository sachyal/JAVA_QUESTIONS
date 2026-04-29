import java.util.Scanner;

public class Question28 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("program to print a string in reverse");
        String str;
        System.out.println("enter a string");
        str = scanner.nextLine();
        int l = str.length();
        String rev = "";
        int i;
        for (i = l - 1; i >= 0; i--) {
            char ch = str.charAt(i);
            rev = rev + ch;

        }
        System.out.println("Reverse String: " + rev);

    }

}
