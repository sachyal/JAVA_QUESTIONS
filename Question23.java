public class Question23 {
    public static void main(String args[]) {
        System.out.println("pattern questions 1");
        int i;

        for (i = 1; i <= 4; i++) {
            int j;
            for (j = 0; j < i; j++) {
                char c = (char) ('A' + j);

                System.out.print(c);

            }

            System.out.println();
        }

    }
}
