import java.util.Scanner;

public class Question32 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("program to converts string init cap(assign directly)");
        String str = "sachin";
        System.out.println("enter a string");
        str = scanner.nextLine();
        int l = str.length();
        String cam = "";
        int i;
        for (i = 0; i < l; i++) {
            char ch = str.charAt(i);
            if (i == 0 && ch >= 'a' && ch <= 'z') {
                char x = (char) (ch - 32);
                cam = cam + x;

            } else {
                cam = cam + ch;
            }

        }
        System.out.println(cam);

    }

}
