import java.util.Scanner;

class Bank {
    private int id;
    private int bal;

    public void getvalue(int x, int y) {
        id = x;
        bal = y;
    }

    public void print() {
        System.out.println("Account id is: " + id);
        System.out.println("Account current balance is: " + bal);
    }

    public float deposit(float a, int b) {
        float d;
        if (id == b) {
            d = bal + a;
            bal = (int) d;
            return d;
        } else {
            return 0;
        }
    }

    public float credit(float ca, int cb) {
        float d;
        if (id == cb) {
            d = bal - ca;
            bal = (int) d;
            return d;
        } else {
            return 0;
        }
    }

}

class Question64 {
    public static void main(String args[]) {
        System.out.println("Bank deposit or credit on the base of id");
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);
        System.out.println("id you want to give");
        int x = scanner.nextInt();
        System.out.println("enter amount");
        int y = scanner.nextInt();
        bank.getvalue(x, y);
        bank.print();
        System.out.println("enter the deposit amount");
        float a = scanner.nextFloat();
        System.out.println("enter the acc. id ");
        int b = scanner.nextInt();
        float d = bank.deposit(a, b);
        System.out.println("amount after the deposit: " + d);
        System.out.println("enter the credit amount ");
        float ca = scanner.nextFloat();
        System.out.println("enter the acc. id ");
        int cb = scanner.nextInt();
        float c = bank.credit(ca, cb);
        System.out.println("amount after credit: " + c);
    }

}
