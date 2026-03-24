package matrices;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Driver {

    public static void main(String[] args) {
        try {
            Matriz m1 = new Matriz(3, 2, true);
            Matriz m2 = new Matriz(3, 2, true);
            Matriz m3 = new Matriz(2, 4, true);

            System.out.println("Matriz m1:");
            System.out.println(m1);

            System.out.println("Matriz m2:");
            System.out.println(m2);

            System.out.println("Suma de m1 + m2:");
            System.out.println(Matriz.sumarDosMatrices(m1, m2));

            System.out.println("Matriz m3:");
            System.out.println(m3);

            System.out.println("Multiplicación de m1 x m3:");
            System.out.println(Matriz.multiplicarDosMatrices(m1, m3));

            System.out.println("Traspuesta de m1:");
            System.out.println(Matriz.traspuesta(m1));

        } catch (DimensionesIncompatibles ex) {
            Logger.getLogger(Driver.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}