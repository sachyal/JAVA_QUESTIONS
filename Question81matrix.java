import java.util.Scanner;

class Matrix {
   private int a[][] = new int[3][3];

   public Matrix(int x[][]) {
      int i;
      for (i = 0; i < 3; i++) {
         int j;
         for (j = 0; j < 3; j++) {
            a[i][j] = x[i][j];
         }
      }
   }

   public void print() {
      int i, j;
      for (i = 0; i < 3; i++) {
         for (j = 0; j < 3; j++) {
            System.out.print(a[i][j] + " ");
         }
         System.out.println();
      }
   }

   public Matrix addm(Matrix m, Matrix m1) {
      int result[][] = new int[3][3];
      Matrix m3 = new Matrix(result);
      int i, j;
      for (i = 0; i < 3; i++) {
         for (j = 0; j < 3; j++) {
            m3.a[i][j] = m.a[i][j] + m1.a[i][j];
         }
      }
      return m3;
   }

   public Matrix subsm(Matrix m, Matrix m1) {
      int result[][] = new int[3][3];
      Matrix m4 = new Matrix(result);
      int i, j;
      for (i = 0; i < 3; i++) {
         for (j = 0; j < 3; j++) {
            m4.a[i][j] = m.a[i][j] - m1.a[i][j];
         }
      }
      return m4;
   }

   public Matrix multim(Matrix m, Matrix m1) {
      int result[][] = new int[3][3];
      Matrix m5 = new Matrix(result);
      int i, j;
      for (i = 0; i < 3; i++) {
         for (j = 0; j < 3; j++) {
            m5.a[i][j] = m.a[i][j] * m1.a[i][j];
         }
      }
      return m5;
   }

}

class Question81matix {
   public static void main(String args[]) {
      Scanner scanner = new Scanner(System.in);
      int x[][] = new int[3][3];
      int i;
      System.out.println("give array its values");
      for (i = 0; i < 3; i++) {
         int j;
         for (j = 0; j < 3; j++) {
            x[i][j] = scanner.nextInt();
         }
         System.out.println();
      }
      Matrix m = new Matrix(x);
      m.print();
      System.out.println();
      Matrix m1 = new Matrix(x);
      Matrix m2 = m1.addm(m1, m);
      m2.print();
      System.out.println();
      Matrix m6 = m1.subsm(m1, m);
      m6.print();
      System.out.println();

      Matrix m7 = m1.multim(m1, m);
      m7.print();

   }

}
