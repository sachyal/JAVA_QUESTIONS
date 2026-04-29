import java.util.Scanner;

public class Question37 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("o char having max ascii value in hello");
        String str = "hello";
        int l = str.length();
        int i;
        int max = str.charAt(0);
        for (i = 0; i < l; i++) {
            int n = (char) (str.charAt(i));
            if (max < n) {
                max = n;
            }
        }
        char x = (char) (max);
        System.out.println("max value in a string:" + x + ":" + max);

    }
}
