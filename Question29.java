import java.util.Scanner;

public class Question29 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("program to check string is palindrome or not");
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
        if (rev.equals(str)) {
            System.out.println("string is palindrome: " + str + " " + rev);
        } else {
            System.out.println("string is not palindrome: " + str + " " + rev);
        }

    }

}
