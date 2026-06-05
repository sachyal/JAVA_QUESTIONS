import java.util.Scanner;

class Array {
    private int arr[] = new int[5];

    public Array() {
        for (int i = 0; i < 5; i++) {
            arr[i] = i + 1;
        }
    }

    public Array(int x[]) {
        int l = x.length;
        int i;
        for (i = 0; i < l; i++) {
            arr[i] = x[i];
        }
    }

    public void print() {
        int i;
        for (i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public int sum(Array a1) {
        int s = 0;
        int i;
        for (i = 0; i < 5; i++) {
            s = s + a1.arr[i];
        }

        return s;
    }
}

class Question85 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array values:");
        int x[] = new int[5];
        int i;
        for (i = 0; i < 5; i++) {
            x[i] = sc.nextInt();
        }

        Array a = new Array();
        a.print();

        Array a1 = new Array(x);
        a1.print();
        int y = a1.sum(a1);
        System.out.println("sum of values passed as argument: " + y);

    }

}
