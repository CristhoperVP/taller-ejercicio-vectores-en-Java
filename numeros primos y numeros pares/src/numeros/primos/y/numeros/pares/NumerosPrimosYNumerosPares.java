package numeros.primos.y.numeros.pares;

import java.util.Random;

public class NumerosPrimosYNumerosPares {

    public static void main(String[] args) {

        int[] numeros = new int[100];

        Random aleatorio = new Random();

        // Llenar el arreglo
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = aleatorio.nextInt(100) + 1;
        }

        // Mostrar numeros primos
        System.out.println("Numeros primos:");

        for (int i = 0; i < numeros.length; i++) {

            int numero = numeros[i];
            boolean primo = numero > 1;

            for (int j = 2; j < numero; j++) {

                if (numero % j == 0) {
                    primo = false;
                    break;
                }
            }

            if (primo) {
                System.out.println(numero);
            
            System.out.println("Numeros pares:");

        for (int k = 0; k < numeros.length; k++) {

    if (numeros[i] % 2 == 0) {
        System.out.println(numeros[k]);{
    }

}
            }
        }
    }
    }
}
    
    
    

