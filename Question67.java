import java.util.Scanner;

class Alphabet {
    private char a;

    public void getvalue(char x) {
        a = x;
    }

    public void print() {
        System.out.println("character value is: " + a);
    }

    public int digit() {
        if (a >= 48 && a <= 57) {
            return 1;
        } else {
            return 0;
        }
    }
}

class Question67 {
    public static void main(String args[]) {
        System.out.println("Charactar constant value checking");
        Scanner scanner = new Scanner(System.in);
        Alphabet al = new Alphabet();
        System.out.println("enter character constant value");
        char x = scanner.next().charAt(0);

        al.getvalue(x);
        al.print();
        int y = al.digit();
        System.out.println("CC is digit then 1 else 0: " + y);
    }

}
