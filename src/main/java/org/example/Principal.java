package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int contPar = 0;
        boolean encontrado = false;

        try{
            System.out.println("Introduce un numero para ver si se encuentra dentro del array: ");
            int num = entrada.nextInt();

            int[] numPred = {10, 25, 8, 45, 12, 33, 17, 9, 41, 6};

            for(int i = 0; i < numPred.length; i++) {// Recorremos el array para saber que longitud tiene
                if(num == numPred[i]) {
                    System.out.println("Encontre tu numero. Esta en la posicion" + i);
                    encontrado = true;

                }
                if (num<0) {
                    throw new IllegalArgumentException("El numero no puede ser negativo");
                }
                if (numPred[i]% 2 ==0) { //Dividimos los datos del array entre 2 para saber si son o no pares
                        contPar += 1;
                }
            }
            if(!encontrado) {
                System.out.println("Este número no está dentro del array.");
            }

            System.out.println("Hay" + contPar + " numeros pares. "); //Imprimimos los numeros pares
            System.out.println("Hay " + (numPred.length - contPar) + " numeros impares.");
            System.out.println("Elementos del array.");

            //for para que recorra el array y lo imprima
            System.out.println("{");
            for(int i = 0; i < numPred.length; i++) {
                if(i>0) System.out.println(","); {
                    System.out.println(numPred[i]);
                }
            }
            System.out.println("}");
        }catch(InputMismatchException error){
            System.out.println("Error: Has introducido un dato que no se encuentra dentro de los parametros del int.");
        }catch(IllegalArgumentException error){
            System.out.println("Error:" + error.getMessage());
        }
    }
}