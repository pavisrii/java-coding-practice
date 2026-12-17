
public class Main {

    interface Dad {
        void showDad();
    }

    interface Mom {
        void showMom();
    }

    static class Child implements Dad, Mom{

        public void showDad() {
            System.out.println("Dad: Doctor");
        }

        public void showMom() {
            System.out.println("Mom: Banker");
        }
    }

    public static void main(String[] args) {

        Child obj = new Child();

        obj.showDad();
        obj.showMom();
    }
}
