public class Question20 {
    public static void main(String args[]) {
        System.out.println("pattern questions 1");
        int i;
        for (i = 1; i <= 4; i++) {
            int j;
            for (j = 1; j <= 4; j++) {
                if (j % 2 == 0) {
                    System.out.print(0);
                } else {
                    System.out.print(1);
                }

            }
            System.out.println();
        }

    }
}
