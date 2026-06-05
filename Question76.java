import java.util.Scanner;

class Search {
    private int arr[] = new int[5];

    public Search(int x[]) {
        int i;
        for (i = 0; i < 5; i++) {
            arr[i] = x[i];
        }
    }

    public void print() {
        int i;
        System.out.println("given array is: ");
        for (i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");

        }
    }

    public int srch(int y) {
        int i;
        int c = 0;
        boolean found = false;
        for (i = 0; i < 5; i++) {
            if (y == arr[i]) {
                c = c + 1;
                found = true;
            }
        }
        if (found) {
            return c;
        } else {
            return 0;
        }
    }
}

class Question76 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int i;
        System.out.println("enter array values:");
        int x[] = new int[5];
        for (i = 0; i < 5; i++) {
            x[i] = scanner.nextInt();
        }
        Search s = new Search(x);
        s.print();
        System.out.println();
        System.out.println("enter the value want to search in array:");
        int y = scanner.nextInt();
        int a = s.srch(y);
        System.out.println("numer of times value available in array is: " + a);
    }

}
