public class Question24 {
    public static void main(String args[]) {
        System.out.println("pattern questions 1");
        int i;

        for (i = 1; i <= 4; i++) {
            int j;
            for (j = i; j < 4; j++) {

                System.out.print(" ");

            }
            for (int k = 1; k <= i; k++) {
                System.out.print("1 ");
            }

            System.out.println();
        }

    }
}
