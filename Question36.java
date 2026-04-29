import java.util.Scanner;

public class Question36 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("display string character adding one one to full then minus from last");
        String str;
        System.out.println("enter a string one");
        str = scanner.nextLine();
        int l1 = str.length();
        int i;
        String str2 = "";

        // First loop: build string step by step
        for (i = 0; i < l1; i++) {
            char ch = str.charAt(i);
            str2 = str2 + ch;
            System.out.print(str2 + " ");
        }

        String temp = str2; // start with full string
        for (i = l1 - 1; i > 0; i--) {
            String str3 = "";
            for (int j = 0; j < i; j++) {
                str3 = str3 + temp.charAt(j);
            }
            System.out.print(str3 + " ");
        }
    }
}
