class A {
    private float a;

    public A() {
        a = 1;
    }

    public A(float x) {
        a = x;
    }

    public void print() {
        System.out.println("value of float a:" + a);
    }

    public float max(A a1, A a2) {
        if (a1.a > a2.a) {
            return a1.a;
        } else {
            return a2.a;
        }
    }

    public float sum(A a1, A a2, A a3) {
        float b = a1.a + a2.a + a3.a;
        return b;
    }
}

class Question84 {
    public static void main(String[] args) {
        A a = new A();
        A a1 = new A(5);
        a.print();

        a1.print();

        A a2 = new A(6);
        a2.print();
        float y = a2.max(a1, a2);
        System.out.println("max b/t obj a1 & a2 is: " + y);

        float z = a2.sum(a, a1, a2);
        System.out.println("Sum of obj a, obj a1 , obj a2 = " + z);

    }

}
