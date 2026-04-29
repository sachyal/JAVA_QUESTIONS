import java.util.Scanner;

class Digit {
    private int a;

    public void getvalue(int x) {
        a = x;
    }

    public void print() {
        System.out.println("Digit number is: " + a);
    }

    public int number() {
        int c = 0;
        int i;
        for (i = a; i > 0; i = i / 10) {
            c = c + 1;
        }

        return c;
    }

    public int sum() {
        int s = 0;
        int i;
        for (i = a; i > 0; i = i / 10) {
            s = s + i % 10;

        }
        return s;
    }

    public int reverse() {
        int rev = 0;
        int i;
        for (i = a; i > 0; i = i / 10) {
            rev = rev * 10 + i % 10;
        }
        return rev;
    }

    public int armstrong() {
        int c = 0;
        int s = 0;
        int i;
        for (i = a; i > 0; i = i / 10) {
            c = c + 1;
        }
        for (i = a; i > 0; i = i / 10) {
            int n = i % 10;
            int cn = 1;
            for (int j = 1; j <= c; j++) {
                cn = cn * n;

            }
            s = s + cn;
        }
        if (s == a) {
            return 1;
        } else {
            return 0;
        }
    }

    public int palindrome() {
        int rev = 0;
        int i;
        for (i = a; i > 0; i = i / 10) {
            rev = rev * 10 + i % 10;
        }
        if (rev == a) {
            return 1;
        } else {
            return 0;
        }

    }

    public int perfect() {
        int s = 0;
        int i;
        for (i = 1; i < a; i++) {
            if (a % i == 0) {
                s = s + i;
            }
        }
        if (s == a) {
            return 1;
        } else {
            return 0;
        }
    }

}

class Question65 {
    public static void main(String args[]) {
        System.out.println(
                "Digit;1-count numbers. 2-r sum, 3- r reverse, 4-armstrong r 1 or 0, 5-palidrme r1 or 0,6-perfect r1 or 0");
        Digit d = new Digit();
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter Digit value");
        int x = scanner.nextInt();

        d.getvalue(x);
        d.print();
        int n = d.number();
        System.out.println("numbers in a digit is: " + n);
        int s = d.sum();
        System.out.println("sum of digits is: " + s);
        int r = d.reverse();
        System.out.println("reverse of digit is: " + r);

        int a = d.armstrong();
        System.out.println("if armstrong then 1 if not then 0: " + a);

        int p = d.palindrome();
        System.out.println("if palindrome then 1 if not then 0: " + p);

        int pf = d.perfect();
        System.out.println("if perfect then 1 if not then 0: " + pf);

    }

}
