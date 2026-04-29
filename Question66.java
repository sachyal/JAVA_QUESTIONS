import java.util.Scanner;

class Calculator {
    private float a;
    private float b;

    public void getvalue(float x, float y) {
        a = x;
        b = y;

    }

    public void print() {
        System.out.println("value of first object: " + a);
        System.out.println("value of second object: " + b);
    }

    public float sum() {
        float c;
        c = a + b;
        return c;
    }

    public float diff() {
        float c;
        c = a - b;
        return c;
    }

    public float multi() {
        float c;
        c = a * b;
        return c;
    }

    public float division() {
        float c;
        c = a / b;
        return c;
    }
}

class Question66 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("calculator program in class");
        System.out.println("enter first value");
        float x = scanner.nextFloat();
        System.out.println("enter second value");
        float y = scanner.nextFloat();
        Calculator c = new Calculator();
        c.getvalue(x, y);
        c.print();
        System.out.println("enter 1 to 4, for calculating values");
        char am = scanner.next().charAt(0);

        switch (am) {
            case '1':
                float d = c.sum();
                System.out.println("sum of both object is: " + d);

                break;

            case '2':
                float e = c.diff();
                System.out.println("Difference in values is: " + e);

                break;

            case '3':
                float f = c.multi();
                System.out.println("Multilication of both objects is: " + f);
                break;

            case '4':
                float g = c.division();
                System.out.println("Division of both objects is: " + g);

            default:
                System.out.println("wrong input run again");
                break;
        }

    }

}
