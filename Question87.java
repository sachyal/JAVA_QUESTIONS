class Circle5 {
    private int r;

    public Circle5() {
        r = 5;
    }

    public Circle5(int x) {
        r = x;
    }

    public void print() {
        System.out.println("radius of circle: " + r);
    }

    public float area() {
        float a = 3.14f * r * r;
        return a;
    }

    public Circle5 sumr(Circle5 c1) {
        Circle5 c4 = new Circle5();
        c4.r = r + c1.r;
        return c4;
    }

    public float friend(Circle5 c1) {
        float b = 2 * 3.14f * c1.r;
        return b;
    }

}

class Question87 {
    public static void main(String args[]) {
        Circle5 c = new Circle5();
        c.print();
        float a = c.area();
        System.out.println("area of circle is: " + a);

        Circle5 c1 = new Circle5(6);
        c1.print();
        float b = c1.area();
        System.out.println("area of obj c1 is : " + b);
        float d = c1.friend(c1);
        System.out.println("circum of circle obj c1 is: " + d);

        Circle5 c3 = c1.sumr(c1);
        c3.print();
    }

}
