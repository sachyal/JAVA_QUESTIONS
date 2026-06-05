class Counter {
    static int count = 0; // static variable

    public Counter() {
        count++; // increments shared count
    }
}

public class Question98 {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        System.out.println("Total objects: " + Counter.count);
    }
}
