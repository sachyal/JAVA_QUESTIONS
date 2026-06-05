import java.util.Scanner;

class Triangle {
   private int h;
   private int b;

   public Triangle(int x, int y) {
      h = x;
      b = y;
   }

   public void print() {
      System.out.println("height of triangle is: " + h);
      System.out.println("breadth of triangle is: " + b);
   }

   public float area() {
      float a;
      a = h * b / 2;
      return a;

   }

   public Triangle diamd(Triangle t) {
      Triangle t3 = new Triangle(h, b);
      t3.h = 2 * t.h;
      t3.b = 2 * t.b;
      return t3;
   }

   public Triangle widthm(Triangle t, Triangle t1, Triangle t2) {
      Triangle t5 = new Triangle(h, b);
      if (t.b > t1.b && t.b > t2.b) {
         t5.b = t.b;
         return t5;
      } else if (t1.b > t.b && t1.b > t2.b) {
         t5.b = t1.b;
         return t5;
      } else {
         t5.b = t2.b;
         return t5;
      }
   }

   public boolean equal(Triangle t, Triangle t2) {
      if (t.h == t2.h && t.b == t2.b) {
         return true;
      } else {
         return false;
      }
   }

   public void maxwidth(Triangle t2) {
      System.out.println("max width in 3 triangles is: " + t2.b);
   }

}

class Question80In {
   public static void main(String args[]) {
      Triangle t = new Triangle(4, 5);
      t.print();
      float a = t.area();
      System.out.println("area of triangle obj t: " + a);
      Triangle t6 = t.diamd(t);
      t6.print();

      Triangle t1 = new Triangle(2, 6);
      t1.print();
      boolean val = t1.equal(t1, t);
      System.out.println("if triangle t1 = triangle t : " + val);

      Triangle t4 = new Triangle(3, 5);
      t4.print();
      Triangle t2 = t4.widthm(t4, t1, t);
      t2.maxwidth(t2);

   }

}
