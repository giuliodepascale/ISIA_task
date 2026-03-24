package matrices;

import java.awt.Dimension;
import java.util.Random;

/**
 *
 * @author galvez
 */
public class Matriz {
    private int[][] datos;
    private Random rnd = new Random();
    
    public Matriz(int filas, int columnas, boolean inicializarAleatorio){
        datos = new int[columnas][];
        for(int i=0; i<columnas; i++){
            datos[i] = new int[filas];
            if (inicializarAleatorio)
                for(int j=0; j<filas; j++)
                    datos[i][j] = rnd.nextInt(100);
        }
    }

    public Matriz(Dimension d, boolean inicializarAleatorio){
        this(d.height, d.width, inicializarAleatorio);
    }
    
    public Dimension getDimension(){
        return new Dimension(datos.length, datos[0].length);
    }
    
    public static Matriz sumarDosMatrices(Matriz a, Matriz b) throws DimensionesIncompatibles { 
        if(!a.getDimension().equals(b.getDimension())) {
            throw new DimensionesIncompatibles("La suma de matrices requiere matrices de las mismas dimensiones");
        }

        int filasA = a.getDimension().height; 
        int columnasA = a.getDimension().width; 
        Matriz matrizResultante = new Matriz(filasA, columnasA, false);

        for (int j = 0; j < filasA; j++) { 
            for (int i = 0; i < columnasA; i++) { 
                matrizResultante.datos[i][j] = a.datos[i][j] + b.datos[i][j]; 
            } 
        } 

        return matrizResultante; 
    }

    public static Matriz multiplicarDosMatrices(Matriz a, Matriz b) throws DimensionesIncompatibles {
        int filasA = a.getDimension().height;
        int columnasA = a.getDimension().width;
        int filasB = b.getDimension().height;
        int columnasB = b.getDimension().width;

        if (columnasA != filasB) {
            throw new DimensionesIncompatibles("La multiplicación requiere que las columnas de la primera matriz coincidan con las filas de la segunda");
        }

        Matriz resultado = new Matriz(filasA, columnasB, false);

        for (int i = 0; i < columnasB; i++) {
            for (int j = 0; j < filasA; j++) {
                int suma = 0;
                for (int k = 0; k < columnasA; k++) {
                    suma += a.datos[k][j] * b.datos[i][k];
                }
                resultado.datos[i][j] = suma;
            }
        }

        return resultado;
    }

    public static Matriz traspuesta(Matriz a) {
        int filas = a.getDimension().height;
        int columnas = a.getDimension().width;

        Matriz resultado = new Matriz(columnas, filas, false);

        for (int i = 0; i < columnas; i++) {
            for (int j = 0; j < filas; j++) {
                resultado.datos[j][i] = a.datos[i][j];
            }
        }

        return resultado;
    }

    @Override
    public String toString(){
        String ret = "";
        ret += "[\n";
        for (int i = 0; i < getDimension().width; i++) {
            ret += "(";
            for (int j = 0; j < getDimension().height; j++) {  
                ret += String.format("%3d", datos[i][j]); 
                if (j != getDimension().height - 1) ret += ", ";
            } 
            ret += ")";
            if (i != getDimension().width - 1) ret += ",";
            ret += "\n";
        } 
        ret += "]\n";
        return ret;
    }
}