public class Question57string {
    public static void main(String args[]) {
        System.out.println("String array question");
        String arr[] = { "Hello", "This", "is", "an", "Example", "of", "String", "Array" };
        int l = arr.length;
        int i, j;
        System.out.println("length of array is: " + l);
        String arr2[] = new String[l];
        System.out.println("part 1");
        for (i = l - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
        System.out.println("part 2");

        for (i = 0; i < l; i++) {
            String n = arr[i];
            String s = "";
            for (j = arr[i].length() - 1; j >= 0; j--) {
                char x = n.charAt(j);
                s = s + x;

            }
            arr2[i] = s;
        }
        for (i = 0; i < l; i++) {
            System.out.print(arr2[i] + " ");
        }
        System.out.println();

        System.out.println("part 3");

        for (i = l - 1; i >= 0; i--) {
            String n = arr[i];
            String s = "";
            for (j = arr[i].length() - 1; j >= 0; j--) {
                char x = n.charAt(j);
                s = s + x;

            }
            arr2[i] = s;
        }
        for (i = l - 1; i >= 0; i--) {
            System.out.print(arr2[i] + " ");
        }

        System.out.println();
        System.out.println("Part 4");
        for (i = 0; i < l; i++) {
            String n = arr[i];
            String s = "";
            if (i % 2 == 0) {
                for (j = 0; j < arr[i].length(); j++) {

                    char x = n.charAt(j);
                    if (x >= 'a' && x <= 'z') {
                        char nx = (char) (x - 32);
                        s = s + nx;
                    } else {
                        s = s + x;
                    }
                }
            } else {
                for (j = 0; j < arr[i].length(); j++) {

                    char x = n.charAt(j);
                    if (x >= 'A' && x <= 'Z') {
                        char nx = (char) (x + 32);
                        s = s + nx;
                    } else {
                        s = s + x;
                    }
                }
            }
            arr2[i] = s;

        }

        for (i = 0; i < l; i++) {
            System.out.print(arr2[i] + " ");
        }

        System.out.println();
        System.out.println("Part 5");
        for (i = 0; i < l; i++) {
            String n = arr[i];
            String s = "";
            for (j = 0; j < arr[i].length(); j++) {
                char x = n.charAt(j);

                if (j == 0) {
                    if (x >= 'a' && x <= 'z') {
                        char nx = (char) (x - 32);
                        s = s + nx;
                    } else {
                        s = s + x;
                    }
                } else {

                    s = s + x;

                }
            }
            arr[i] = s;
        }
        for (i = 0; i < l; i++) {
            System.out.print(arr[i] + " ");
        }
    }

}
