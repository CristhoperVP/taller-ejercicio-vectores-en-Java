
package numeros.mayores.y.menores;

import java.util.Random;


public class NumerosMayoresYMenores {

    public static void main(String[] args) {
        int[] numeros = new int[100];

        Random aleatorio = new Random();

        // Llenar el arreglo
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = aleatorio.nextInt(100) + 1;
        }

        // Mostrar los numeros
        System.out.println("Numeros generados:");

        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }

        // Encontrar mayor y menor
        int mayor = numeros[0];
        int menor = numeros[0];

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("El numero mayor es: " + mayor);
        System.out.println("El numero menor es: " + menor);

    }
}
        
       
    
   

    
    

