import java.util.Scanner;

public class Question33 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("check two string are same(both cases)");
        String str;
        String str2;
        System.out.println("enter a string one");
        str = scanner.nextLine();
        System.out.println("enter String two");
        str2 = scanner.nextLine();
        int l1 = str.length();
        int l2 = str2.length();
        String str3 = "";

        if (str.equals(str2)) {
            System.out.println("both strings are same");

        } else {
            if (l1 == l2) {
                int i;
                for (i = 0; i < l1; i++) {
                    char ch = str.charAt(i);
                    if (i == 0) {
                        if (ch >= 'a' && ch <= 'z') {
                            char x = (char) (ch - 32);
                            str3 = str3 + x;
                        } else {
                            str3 = str3 + ch;
                        }
                    }

                    else {
                        str3 = str3 + ch;
                    }

                }
                if (str3.equals(str2)) {
                    System.out.println("both strings are equals");
                } else {
                    System.out.println("strings are not equal");
                }
            } else {
                System.out.println("string are not equals");
            }
        }

    }

}
