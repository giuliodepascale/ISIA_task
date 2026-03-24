package matrices;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Driver {

    public static void main(String[] args) {
        try {
            Matriz m1 = new Matriz(3, 2, true);
            Matriz m2 = new Matriz(2, 4, true);

            System.out.println("Matriz 1:");
            System.out.println(m1);

            System.out.println("Matriz 2:");
            System.out.println(m2);

            System.out.println("Multiplicacion:");
            System.out.println(Matriz.multiplicarDosMatrices(m1, m2));

        } catch (DimensionesIncompatibles ex) {
            Logger.getLogger(Driver.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}