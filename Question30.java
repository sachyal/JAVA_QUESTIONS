import java.util.Scanner;

public class Question30 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("covert a String to upper-case");
        String str;
        System.out.println("enter a string");
        str = scanner.nextLine();
        int l = str.length();
        String cp = "";
        int i;
        for (i = 0; i < l; i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                char x = (char) (ch - 32);
                cp = cp + x;

            } else {
                cp = cp + ch;
            }

        }
        System.out.println(cp);

    }

}
