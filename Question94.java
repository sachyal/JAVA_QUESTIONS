class person {
    private int id;
    private String name;

    public person() {

    }

    public person(int id) {
        this.id = id;
    }

    public person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void print() {
        System.out.println(id + " " + name);
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

class Question94 {
    public static void main(String args[]) {
        person p1 = new person(2);
        p1.print();
        p1.setName("sohan");
        p1.print();
        person p2 = new person(1, "rohan");
        int id = p2.getId();
        System.out.println(id);

    }

}
