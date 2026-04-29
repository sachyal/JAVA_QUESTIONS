import java.util.Scanner;

public class Question31 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("covert a String to Lower-case");
        String str;
        System.out.println("enter a string");
        str = scanner.nextLine();
        int l = str.length();
        String sml = "";
        int i;
        for (i = 0; i < l; i++) {
            char ch = str.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                char x = (char) (ch + 32);
                sml = sml + x;

            } else {
                sml = sml + ch;
            }

        }
        System.out.println(sml);

    }

}
