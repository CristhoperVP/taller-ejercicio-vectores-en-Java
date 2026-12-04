package arreglo.de.forma.ascendente.y.promedio.del.arreglo;

import java.util.Random;

public class ArregloDeFormaAscendenteYPromedioDelArreglo {

     
    public static void main(String[] args) {
      
         int[] numeros = new int[100];
        Random aleatorio = new Random();

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = aleatorio.nextInt(100) + 1;
        }

        int sumaTotal = 0;

        for (int n = 0; n < numeros.length; n++) {
            sumaTotal = sumaTotal + numeros[n];
        }

        double promedio = (double) sumaTotal / numeros.length;

        System.out.println("La suma de los 100 numeros es: " + sumaTotal);
        System.out.println("El promedio del arreglo es: " + promedio);
    }
}
    