package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String verde="\u001B[32m";
        String rojo="\u001B[31m";
        String amarillo="\u001B[33m";
        String azul="\u001B[34m";
        String purpura="\u001B[35m";
        String negro="\u001B[30";

        System.out.println(verde+"*** FABRICA DE LICORES DE ANTIOQUIA \uD83E\uDD42 ***");
        System.out.println(azul+"****************************");

        Scanner leerDatos = new Scanner(System.in);

        System.out.println("Bienvenido: ");
        System.out.println("Ingresa tu usuario:\uD83E\uDDCD\u200D♂\uFE0F : ");
        String nombreUsuario= leerDatos.nextLine();

        System.out.println("Ingresa tu contraseña:\uD83D\uDD11 : ");
        String contraseñaUsuario=leerDatos.nextLine();

        System.out.println(purpura+"El usuario ingresado fue: "+nombreUsuario);
        System.out.println("La contraseña ingresada fue: "+contraseñaUsuario);


    }
}