package matrices;

public class Driver {

    public static void main(String[] args) {
        Matriz m1 = new Matriz(3, 4, true);

        System.out.println("Matriz original:");
        System.out.println(m1);

        System.out.println("Traspuesta:");
        System.out.println(Matriz.traspuesta(m1));
    }
}