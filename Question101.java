class Person {
    protected int id;
    protected String name;

    public void setvalueperson(int x, String y) {
        id = x;
        name = y;
    }

    public void printperson() {
        System.out.println("id:" + id + " name:" + name);
    }

}

class Student extends Person {
    protected int fees;

    public void setvaluestudent(int x1) {
        fees = x1;
    }

    public void printstudent() {
        System.out.println("fees: " + fees);
    }

}

class Teacher extends Person {
    protected int salary;

    public void setvalueteacher(int x2) {
        salary = x2;
    }

    public void printteacher() {
        System.out.println("salary: " + salary);
    }
}

class Question101 {
    public static void main(String args[]) {
        Student s = new Student();
        s.setvalueperson(1, "Gopal");
        s.printperson();

        s.setvaluestudent(20);
        s.printstudent();

        Teacher t = new Teacher();
        t.setvalueteacher(20000);
        t.printteacher();
    }

}
