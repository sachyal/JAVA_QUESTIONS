import java.util.Scanner;

class RectangleA {
    private int l;
    private int b;

    public RectangleA() {
        l = 0;
        b = 0;
    }

    public RectangleA(int x, int y) {
        l = x;
        b = y;
    }

    public void print() {
        System.out.println("b=" + b + " " + " l= " + l);
    }

    public int area() {
        return l * b;
    }
}

class Question92 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        RectangleA r[] = new RectangleA[3];
        int i, l, b;
        for (i = 0; i < r.length; i++) {
            System.out.println(r[i]);
        }
        for (i = 0; i < 3; i++) {
            System.out.println("Enter Value of length and breadth");
            l = sc.nextInt();
            b = sc.nextInt();
            r[i] = new RectangleA(l, b);
        }
        for (i = 0; i < 3; i++) {
            // System.out.println(r[i]);
            int a = r[i].area();
            System.out.println("area of rectanlge is " + a);
            r[i].print();
        }

    }

}
