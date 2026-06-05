import java.util.Scanner;

class TriangleA {
    private int b;
    private int h;

    public TriangleA() {
        b = 0;
        h = 0;
    }

    public TriangleA(int x, int y) {
        b = x;
        h = y;
    }

    public void print() {
        System.out.println("Base: " + b + " Height: " + h);
    }

    public double area() {
        return 0.5 * b * h;
    }
}

class Question95 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Give how many triangle you want :)");
        int n = sc.nextInt();
        int i, h, b;
        TriangleA t[] = new TriangleA[n];
        for (i = 0; i < n; i++) {
            System.out.println(t[i]);
        }
        for (i = 0; i < n; i++) {
            System.out.println("Enter Triangle Height:) " + "Triangle" + (i + 1));
            h = sc.nextInt();
            System.out.println("Enter Base for Triangle:) " + "Triangle" + (i + 1));
            b = sc.nextInt();
            t[i] = new TriangleA(b, h);
        }
        for (i = 0; i < n; i++) {
            double z = t[i].area();
            System.out.println("area of trianle " + (i + 1) + ": " + z);
            t[i].print();
        }

    }

}
