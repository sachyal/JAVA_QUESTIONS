import java.util.Scanner;

class Account {
    private int an;
    private String name;
    private float bal;

    public Account(int x, String y, float z) {
        an = x;
        name = y;
        bal = z;
    }

    public void print() {
        System.out.println("Account number: " + an + ", Account holder name: " + name + ", Balance: " + bal);
    }

    public void addm(Account a, int m) {
        a.bal = a.bal + m;

    }

    public void subsm(Account a, int m) {
        a.bal = a.bal - m;
        if (a.bal > 0) {
            System.out.println("balance is available");
        } else {
            System.out.println("balance is not available or in negitive");
        }
    }

    public Account max(Account a, Account a1, int m) {
        a.bal = a.bal + m;
        a1.bal = a1.bal + m;
        if (a.bal > a1.bal) {
            return a;

        } else {
            return a1;
        }
    }

}

class Question90 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        Account a = new Account(1, "Sachin", 500);
        a.print();
        System.out.println("enter the amount deposit or credit");
        int m = scanner.nextInt();
        a.addm(a, m);
        System.out.println("amount after adding");
        a.print();
        a.subsm(a, m);
        System.out.println("amount after substracting");
        a.print();

        Account a1 = new Account(2, "Rajat", 800);
        a1.print();
        Account a2 = a1.max(a, a1, 300);
        System.out.println("print the account with max balance");
        a2.print();
    }
}
