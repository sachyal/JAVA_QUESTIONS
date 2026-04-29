class Time {
    private int h;
    private int m;

    public void getvalue(int x, int y) {
        h = x;
        m = y;

    }

    public void print() {
        System.out.println("Time in hours: " + h);
        System.out.println("Time in minutes: " + m);
    }

    public int minutes() {
        int a;
        a = h * 60;
        return a + m;
    }

    public float hour() {
        float a;
        a = m / 60f;
        return a + h;
    }

}

class Question61 {
    public static void main(String args[]) {
        System.out.println("Time in hours and minutes");
        Time t = new Time();
        int x = 2;
        int y = 70;
        t.getvalue(x, y);
        t.print();

        int a = t.minutes();
        System.out.println("Time in minutes is: " + a);

        float b = t.hour();
        System.out.println("Time in hours: " + b);

    }

}
