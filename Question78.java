import java.util.Scanner;

class Mystring {
    private String str;

    public Mystring(String a) {
        str = a;
    }

    public void alpha() {
        int l = str.length();
        int i;
        System.out.println("number of alphabets are: " + l);

    }

    public void vowels() {
        int l = str.length();
        int i;
        int c = 0;
        boolean v = false;
        for (i = 0; i < l; i++) {
            char x = str.charAt(i);
            if (x == 'A' || x == 'a' || x == 'E' || x == 'e' || x == 'I' || x == 'i' || x == 'O' || x == 'o' || x == 'U'
                    || x == 'u') {
                c = c + 1;
                v = true;
            }
        }
        if (v) {
            System.out.println("count of vowels in string: " + c);
        } else {
            System.out.println("count of vowels in a string: " + c);
        }
    }

    public void rev() {
        int i;
        int l = str.length();
        String str1 = "";
        for (i = l - 1; i >= 0; i--) {
            char x = str.charAt(i);
            str1 = str1 + x;
        }
        System.out.println(str1);
    }
}

class Question78 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter String Value");
        String a = scanner.nextLine();
        Mystring s = new Mystring(a);
        s.alpha();
        s.vowels();
        s.rev();

    }

}
