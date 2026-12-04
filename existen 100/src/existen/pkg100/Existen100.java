package existen.pkg100;

import java.util.Random;

public class Existen100 {

    public static void main(String[] args) {

        int[] numeros = new int[100];
        boolean existe = false;

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random() * 100) + 1;

            if (numeros[i] == 100) {
                existe = true;
            }
        }

        if (existe) {
            System.out.println("Existe cien");
        } else {
            System.out.println("No existe cien");
        }
    }
}
        
    
    

