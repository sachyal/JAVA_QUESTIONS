class StIt {
    private int a;
    private static int b;
    static {
        System.out.println("static variable");
        b = 5;
        System.out.println(b);
    }
    {
        a = 2;
    }

    public StIt() {
        System.out.println("default constructor");

    }

    public StIt(int a) {
        this.a = a;
    }

    public void print() {
        System.out.println("b:" + b + " a:" + a);
    }
}

class Question97 {
    public static void main(String args[]) {
        StIt st = new StIt();
        st.print();
        StIt st1 = new StIt(3);
        st1.print();
        StIt st2 = new StIt(4);
        st2.print();
    }

}
