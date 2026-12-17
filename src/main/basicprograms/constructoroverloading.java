
public class constructoroverloading {

    String name;
    int age;

    constructoroverloading() {
        name = "NA";
        age = 0;
    }

    constructoroverloading(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        constructoroverloading s1 = new constructoroverloading();
        constructoroverloading s2 = new constructoroverloading("Pavisrii", 22);

        s1.display();
        s2.display();
    }
}
