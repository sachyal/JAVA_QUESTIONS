import java.util.Scanner;

class Array3 {
    private int a[] = new int[5];
    private int b[] = new int[5];
    private int c[] = new int[5];
    private int d[] = new int[5];

    public Array3(int x[]) {
        int i;
        for (i = 0; i < 5; i++) {
            a[i] = x[i];
        }
    }

    public void trans() {
        int i;
        for (i = 0; i < 5; i++) {
            b[i] = a[i] * 2;
        }

    }

    public void rev() {
        int i;
        int j = 0;
        for (i = 4; i >= 0; i--) {
            c[j] = a[i];
            j = j + 1;

        }
    }

    public void transum() {
        int i;
        for (i = 0; i < 5; i++) {
            d[i] = a[i] + b[i] + c[i];
        }
    }

    public void print() {
        int i;
        System.out.println("all arrays a,b,c,d");
        System.out.println("array a:");
        for (i = 0; i < 5; i++) {
            System.out.print(a[i] + " ");

        }
        System.out.println();
        System.out.println("array b:");
        for (i = 0; i < 5; i++) {
            System.out.print(b[i] + " ");

        }
        System.out.println();
        System.out.println("array c:");
        for (i = 0; i < 5; i++) {
            System.out.print(c[i] + " ");

        }
        System.out.println();
        System.out.println("array d:");
        for (i = 0; i < 5; i++) {
            System.out.print(d[i] + " ");

        }
    }
}

class Question75 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int x[] = new int[5];
        int i;
        System.out.println("give array values: ");
        for (i = 0; i < 5; i++) {
            x[i] = scanner.nextInt();
        }
        Array3 a = new Array3(x);
        a.trans();
        a.rev();
        a.transum();
        a.print();
    }

}
