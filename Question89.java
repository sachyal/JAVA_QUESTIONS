class Box {
    private int l;
    private int b;
    private int h;

    public Box() {
        l = 1;
        b = 2;
        h = 3;
    }

    public Box(int x, int y, int z) {
        l = x;
        b = y;
        h = z;
    }

    public void print() {
        System.out.println("Box diamensions: " + "l:" + l + " b:" + b + " h:" + h);
    }

    public int volume() {
        int v = l * b * h;
        return v;
    }

    public Box sum(Box b1) {
        Box b3 = new Box(l, b, h);
        b3.l = l + b1.l;
        b3.b = b + b1.b;
        b3.h = h + b1.h;

        return b3;

    }
}

class Question89 {
    public static void main(String args[]) {
        Box b = new Box();
        b.print();
        int a = b.volume();
        System.out.println("volume of box is: " + a);

        Box b1 = new Box(4, 3, 5);
        b1.print();
        int v = b1.volume();
        System.out.println("volume of box b1 is: " + v);
        Box b2 = b1.sum(b1);
        b2.print();

    }

}
