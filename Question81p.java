class Data {
    private int a;

    public Data() {
        a = 1;
    }

    public Data(int x) {
        a = x;
    }

    public void print() {
        System.out.println("integer value is: " + a);
    }

    public void evenodd(Data d2) {
        if (d2.a % 2 == 0) {
            System.out.println("value of obj is even");
        } else {
            System.out.println("Value of obj is odd");
        }
    }

    public int max(Data d1, Data d2) {
        if (d1.a > d2.a) {
            return d1.a;
        } else {
            return d2.a;
        }
    }

    public Data obj(Data d1, Data d2) {
        Data d3 = new Data();
        d3.a = a + d1.a + d2.a;
        return d3;
    }
}

class Question81p {
    public static void main(String args[]) {
        Data d = new Data();
        d.print();

        Data d1 = new Data(4);
        d1.print();
        d1.evenodd(d1);

        Data d2 = new Data(5);
        d2.print();
        d2.evenodd(d2);
        int y = d2.max(d1, d2);
        System.out.println("max value b/w obj d1 and obj d2: " + y);

        Data d4 = d2.obj(d1, d2);
        d4.print();

    }

}
