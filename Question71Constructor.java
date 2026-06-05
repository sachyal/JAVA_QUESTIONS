import java.util.Scanner;

class Array {
    private int arr[] = new int[5];

    public Array() {
        int i, j = 1;
        for (i = 0; i < 5; i++) {
            arr[i] = j;
            j = j + 1;
        }
    }

    public Array(int x[]) {
        int i;
        for (i = 0; i < 5; i++) {
            arr[i] = x[i];
        }
    }

    public void print() {
        int i;
        System.out.println("given array is:");
        for (i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public int max() {
        int i;
        int max = arr[0];
        for (i = 0; i < 5; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        return max;
    }
}

class Question71Constructor {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int x[] = new int[5];
        Array a = new Array();
        int y = a.max();
        System.out.println("max in a array is: " + y);
        int i;
        System.out.println("enter array values");
        for (i = 0; i < 5; i++) {
            x[i] = scanner.nextInt();
        }

        Array a1 = new Array(x);
        a1.print();
        int z = a1.max();
        System.out.println();
        System.out.println("max number in a array is: " + z);

    }

}
