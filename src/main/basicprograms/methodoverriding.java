
public class methodoverriding {

    static class Father {
        void details() {
            System.out.println("Gender: Male");
            System.out.println("Profession: Doctor");
        }
    }

    static class Son extends Father {
        @Override
        void details() {
            System.out.println("Gender: Male");
            System.out.println("Profession: Engineer");
        }
    }

    public static void main(String[] args) {

        Father f = new Son();
        f.details();

    }
}
