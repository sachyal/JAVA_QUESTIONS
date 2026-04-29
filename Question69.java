import java.util.Scanner;

class Palin {
    private String str;

    public void getvalue(String x) {
        str = x;

    }

    public void print() {
        System.out.println("String value " + str);
    }

    public String reverse() {
        String rev = "";
        int l = str.length();
        int i;
        for (i = l - 1; i >= 0; i--) {
            char x = str.charAt(i);
            rev = rev + x;

        }
        return rev;
    }

    public boolean palidrme() {
        String rev = "";
        int l = str.length();
        int i;
        for (i = l - 1; i >= 0; i--) {
            char x = str.charAt(i);
            rev = rev + x;

        }
        if (rev.equals(str)) {
            return true;
        } else {
            return false;
        }

    }

}

class Question69 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("String program in class palin");
        System.out.println("enter String value");
        String x = scanner.nextLine();
        Palin p = new Palin();
        p.getvalue(x);
        p.print();

        String rev = p.reverse();
        System.out.println("Reverse of a String : " + rev);

        boolean pal = p.palidrme();
        System.out.println(" Object is palindrome True else false: " + pal);

    }

}
