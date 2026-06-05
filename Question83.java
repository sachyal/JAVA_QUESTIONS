class B {
    private int a;
    private int b;

    public B() {
        a = 1;
        b = 2;
    }

    public B(int x, int y) {
        a = x;
        b = y;
    }

    public void print() {
        System.out.println("value of int a:" + a);
        System.out.println("value of int b: " + b);
    }

    public int max(B b1) {
        if (b1.a > b1.b) {
            return b1.a;
        } else {
            return b1.b;
        }

    }
}

class Question83 {
    public static void main(String args[]) {
        B b = new B();
        b.print();

        B b1 = new B(5, 7);
        b1.print();
        int z = b1.max(b1);
        int c = b.max(b);
        System.out.println("max value of obj b1: " + c);
        System.out.println("max value of obj b1: " + z);
    }

}
