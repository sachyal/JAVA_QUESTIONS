public class D {
    public static void main(String args[]) {
        System.out.println("Program to distant an array");
        int arr[] = { 1, 2, 2, 3, 3 };
        int l = arr.length;

        System.out.println("array before Distant");
        for (int i = 0; i < l; i++) {
            System.out.print(arr[i]);
        }
        int[] arr3 = new int[l];
        int s = 0;
        for (int i = 0; i < l; i++) {
            boolean duplicate = false;
            for (int j = 0; j < s; j++) {
                if (arr[i] == arr3[j]) {
                    duplicate = true;
                    break;

                }
            }
            if (!duplicate) {
                arr3[s] = arr[i];
                s = s + 1;
            }
        }
        System.out.println();
        System.out.println("first array distant");
        for (int i = 0; i < s; i++) {
            System.out.print(arr3[i]);
        }

        // Build distinct array
        int[] arr2 = new int[l];
        int size = 0;

        for (int i = 0; i < l; i++) {
            boolean duplicate = false;
            for (int j = 0; j < size; j++) {
                if (arr[i] == arr2[j]) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                arr2[size] = arr[i];
                size++;
            }
        }
        System.out.println();

        System.out.println("second array distant");
        for (int i = 0; i < size; i++) {
            System.out.print(arr2[i]);
        }

    }

}
