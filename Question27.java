import java.util.Scanner;

public class Question27 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("input a string and pint no. of vowels");
        String str;
        System.out.println("enter a string");
        str = scanner.nextLine();
        int l = str.length();
        int v = 0;
        int i;
        for (i = 0; i < l; i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'A' || ch == 'e' || ch == 'E' || ch == 'I' || ch == 'i' || ch == 'O' || ch == 'o'
                    || ch == 'U' || ch == 'u') {
                v = v + 1;
            }

        }
        System.out.println("vowels count: " + v);

    }

}
