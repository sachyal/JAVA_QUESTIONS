class Profit_Loss {
    private int s;
    private int c;

    public void getvalue(int x, int y) {
        c = x;
        s = y;
    }

    public void print() {
        System.out.println("Cost price is: " + c);
        System.out.println("Selling price is: " + s);
    }

    public float prtage() {
        float p;
        int a;
        if (s == c) {
            return p = 0;
        } else if (s > c) {
            a = s - c;
            p = (a / c) * 100f;
            return p;
        } else {
            a = c - s;
            p = (a / c) * 100f;
            return p;
        }
    }

}

class Question63 {
    public static void main(String args[]) {
        System.out.println("Profit or loss percentage printing");
        Profit_Loss pl = new Profit_Loss();
        int x = 33;
        int y = 66;
        pl.getvalue(x, y);
        pl.print();

        float f = pl.prtage();
        System.out.println("Percentage of profit or loss: " + f);
    }

}
