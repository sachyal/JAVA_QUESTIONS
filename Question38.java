import java.util.Scanner;

public class Question38 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Print HELLO as HeLlO");
        String str = "HELLO";
        System.out.println(str);
        int l1 = str.length();
        String str2 = "";
        int i;
        for (i = 0; i < l1; i++) {
            if (i % 2 != 0) {
                char x = str.charAt(i);
                char ch = (char) (x + 32);
                str2 = str2 + ch;
            } else {
                str2 = str2 + (str.charAt(i));
            }

        }
        System.out.println(str2);

    }
}
