class Circle {
    private int r;

    public void getvalue(int x) {
        r = x;
    }

    public void print() {
        System.out.println("radius of circle is: " + r);
    }

    public float area() {
        float a;
        a = 3.14f * r * r;
        return a;
    }

    public float circum() {
        float c;
        c = 2 * 3.14f * r;
        return c;
    }

}

class Question58 {
    public static void main(String args[]) {
        System.out.println("class quesion to print area and circum of circle");
        Circle c = new Circle();
        int x = 3;
        float y, z;
        c.getvalue(x);
        y = c.area();
        c.print();
        System.out.println("area of circle: " + y);
        z = c.circum();
        System.out.println("circumference of circle: " + z);
    }

}
