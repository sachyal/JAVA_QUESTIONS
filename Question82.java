class Evenodd {
    private int a;

    public Evenodd(int x) {
        a = x;
    }

    public void print() {
        System.out.println("value of int is: " + a);
    }

    public int eod(Evenodd eo) {
        if (eo.a % 2 == 0) {
            return 1;
        } else {
            return 0;
        }
    }

    public float avg(Evenodd eo, Evenodd eo1) {
        float b = (eo.a + eo1.a) / 2f;
        return b;
    }

    public Evenodd sum(Evenodd eo, Evenodd eo1) {
        Evenodd eo2 = new Evenodd(a);
        eo2.a = a + eo.a + eo1.a;

        return eo2;
    }
}

class Question82 {
    public static void main(String args[]) {
        Evenodd eo = new Evenodd(5);
        eo.print();
        int y = eo.eod(eo);
        System.out.println("value is even if 1 else 0: " + y);

        Evenodd eo1 = new Evenodd(7);
        eo1.print();
        int z = eo1.eod(eo);
        System.out.println("value is even if 1 else 0: " + z);
        float b = eo1.avg(eo, eo1);
        System.out.println("average of both values is: " + b);

        Evenodd eo3 = eo1.sum(eo, eo1);
        System.out.println("sum of both obj and current value");
        eo3.print();

    }

}
