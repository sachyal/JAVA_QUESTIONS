class Rectangle5 {
    private int l;
    private int b;

    public Rectangle5() {
        l = 3;
        b = 4;
    }

    public Rectangle5(int x, int y) {
        l = x;
        b = y;
    }

    public void print() {
        System.out.println("Lengh & breadth of rectangle: " + "l: " + l + " b: " + b);
    }

    public int area() {
        int a = l * b;
        return a;
    }

    public Rectangle5 sum(Rectangle5 r1) {
        Rectangle5 r3 = new Rectangle5(l, b);
        r3.l = l + r1.l;
        r3.b = b + r1.b;
        return r3;
    }
}

class Question88 {
    public static void main(String args[]) {
        Rectangle5 r = new Rectangle5();
        r.print();
        int a = r.area();
        System.out.println("area of rectangle is: " + a);

        Rectangle5 r1 = new Rectangle5(4, 6);
        r1.print();
        int c = r1.area();
        System.out.println("area of rectangle is: " + c);
        Rectangle5 r2 = r1.sum(r1);
        r2.print();

    }

}
