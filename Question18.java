public class Question18 {
    public static void main(String args[]) {
        System.out.println("sum of all digits of numbers b/t 1 to 500");
        int i;
        int sum = 0;
        for (i = 1; i <= 500; i++) {
            int j;
            for (j = i; j > 0; j = j / 10) {
                sum = sum + j % 10;

            }
        }
        System.out.println("sum of 1 to 500: " + sum);

    }

}
