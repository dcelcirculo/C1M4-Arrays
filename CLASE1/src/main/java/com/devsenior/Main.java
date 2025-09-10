package com.devsenior;

public class Main {
    public static void main(String[] args) {
        metodo1();
        metodo3();
    }

    private static void metodo1() {
        int[] numeros = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int resultado = SumarNumeros(numeros);
        System.out.println("La suma es: " + resultado);
        int id1 = 12;
        int id2 = 34;
        int id3 = 45;
        int id4 = 67;
        int id5 = 89;

        int[] ids = { 12, 34, 45, 67, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100 };

        System.out.println(ids.length); // Imprime 16 que es el tamaño del arreglo
        System.out.println(ids[ids.length - 1]); // Imprime 100 que es el ultimo elemento del arreglo
        System.out.println(ids[5]); // Imprime 90 que es el primer elemento del arreglo
        ids[5] = 22; // Cambia el valor del elemento en la posicion 5
        System.out.println(ids[5]); // Imprime 22 que es el nuevo valor del elemento en la posicion 5

    }

    public static int SumarNumeros(int[] numeros) {
        int suma = 0;
        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }
        return suma;
    }

    public static void metodo3() {

        double[][] notasEstudiantes = {
                { 4.5, 3.2, 5.0, 2.8, 4.0, 3.8 },
                { 3.5, 4.2, 4.8, 3.9 },
                { 4.0, 4.5, 4.2, 3.8, 4.6 },
                { 2.5, 3.2, 4.0 },
                { 4.5, 4.2, 4.8, 4.9, 5.0 }
        };

        for (int i = 0; i < notasEstudiantes.length; i++) {
            // System.out.println("Notas del estudiante " + (i + 1) + ":");
            for (int j = 0; j < notasEstudiantes[i].length; j++) {
                System.out.print(notasEstudiantes[i][j] + " || ");
            }
            System.out.println();
        }
    }

}