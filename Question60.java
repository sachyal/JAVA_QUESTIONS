class Loan {
    private int pa;
    private int ri;
    private int ny;

    public void getvalue(int x, int y, int z) {
        pa = x;
        ri = y;
        ny = z;
    }

    public void print() {
        System.out.println("Principal amount is: " + pa);
        System.out.println("Rate of interest is: " + ri);
        System.out.println("Number of years is: " + ny);
    }

    public float simpleint() {
        float a;
        a = pa * ri * ny / 100;
        return a;
    }

    public float compint() {
        float ca = pa;
        float ci;
        int i;
        for (i = 1; i <= ny; i++) {
            ca = ca * (1 + (ri / 100f));
        }

        ci = ca - pa;
        return ci;

    }
}

class Question60 {
    public static void main(String args[]) {
        System.out.println("laon to calculate SI and CI");
        int x = 10000;
        int y = 10;
        int z = 3;
        Loan l = new Loan();

        l.getvalue(x, y, z);
        l.print();

        float b = l.simpleint();
        System.out.println("simple interest is: " + b);

        float c = l.compint();
        System.out.println("compound interest is: " + c);

    }

}
