class Distance {
    private int inch;

    public void getvalue(int x) {
        inch = x;
    }

    public void print() {
        System.out.println("Distance in inches is: " + inch);
    }

    public float feet() {
        float f;
        f = inch / 12f;
        return f;
    }

}

class Question62 {
    public static void main(String args[]) {
        System.out.println("Distance inches to feet convert");
        Distance d = new Distance();
        int x = 33;
        d.getvalue(x);
        d.print();

        float f = d.feet();
        System.out.println("Distance in feets is: " + f);
    }

}
