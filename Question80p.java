import java.util.Scanner;

class Circle2 {
    int r;

    public Circle2(int radius) {
        r = radius;
    }

    // Print details of this circle
    public void print() {
        System.out.println("Circle radius: " + r);
    }

    // Calculate area of this circle
    public float area() {
        return 3.14f * r * r;
    }

    // Calculate area of another circle (object as argument)
    public float area1(Circle2 c1) {
        return 3.14f * c1.r * c1.r;
    }

    // Return a new Circle with doubled radius (object as return type)
    public Circle2 rad(Circle2 c1) {
        return new Circle2(2 * c1.r);
    }
}

class Question80p {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        Circle2 c1 = new Circle2(5);
        c1.print();

        float a1 = c1.area1(c1);
        System.out.println("Objects given as argument to print area: " + a1);

        System.out.println("Printing area, object as return type ");
        Circle2 c2 = c1.rad(c1);
        c2.print();
    }
}
