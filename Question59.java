class Rectangle {
    private int l;
    private int b;

    public void getvalue(int x, int y) {
        l = x;
        b = y;
    }

    public void print() {
        System.out.println("length of rectangle " + l);
        System.out.println("breadth of rectangle: " + b);
    }

    public int area() {
        int a;
        a = l * b;
        return a;
    }

    public int peri() {
        int p;
        p = 2 * (l + b);
        return p;
    }

}

class Question59 {
    public static void main(String args[]) {
        System.out.println("class quesion to print area and perimeter of rectangle");
        Rectangle r = new Rectangle();
        int x = 3;
        int y = 5;
        int a, b;
        r.getvalue(x, y);
        a = r.area();
        r.print();
        System.out.println("area of rectangle: " + a);
        b = r.peri();
        System.out.println("perimeter of rectangle: " + b);
    }

}
