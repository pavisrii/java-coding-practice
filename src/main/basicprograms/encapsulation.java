
public class encapsulation {

    private String name;
    private int age;

    public void setDetails(String n, int a) {
        name = n;
        age = a;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {

        encapsulation s = new encapsulation();

        s.setDetails("Pavithra", 22);

        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
    }
}
