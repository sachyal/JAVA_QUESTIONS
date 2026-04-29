import java.util.Scanner;

public class Question26 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("input a string and pint no. of capital letters, smll letters, special letters amd digits");
        String str;
        System.out.println("enter a string");
        str = scanner.nextLine();
        int l = str.length();
        int cl = 0;
        int sml = 0;
        int spl = 0;
        int digit = 0;
        int i;
        for (i = 0; i < l; i++) {
            char ch = str.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                cl = cl + 1;
            } else if (ch >= 'a' && ch <= 'z') {
                sml = sml + 1;
            } else if (ch >= 48 && ch <= 57) {
                digit = digit + 1;
            } else {
                spl = spl + 1;
            }
        }
        System.out.println("small letters count: " + sml);
        System.out.println("capital letters count: " + cl);
        System.out.println("digits count: " + digit);
        System.out.println("special letters count: " + spl);

    }

}
