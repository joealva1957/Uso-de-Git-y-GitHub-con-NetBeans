/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

/**
 *
 * @author ignac
 */

import java.util.Scanner;

public class Mavenproject1 {

    public static void main(String[] args) {
        
        Cancion objCancion1 = new Cancion();
        Cancion objCancion2 = new Cancion("Wake Up", "Rage Against The Machine",363, true, 'y');
        
        objCancion1.setTitulo("This Is The New Shift");
        objCancion1.setArtista("Marilyn Manson");
        objCancion1.setTiempoDuracion(259);
        objCancion1.setFavorita(true);
        objCancion1.setDescargada('n');
        
        System.out.println("El titulo de la cancion es: " + objCancion1.getTitulo());
        System.out.println("El artista de la cancion es: " + objCancion1.getArtista());
        
        System.out.println();
        
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese el primer numero:");
        int num1 = sc.nextInt();
        System.out.println("ingrese el segundo numero: ");
        int num2 = sc.nextInt();
        int result = num1 + num2;
        System.out.println("El resultado es: " + result);
        sc.close();
        System.out.println("Hello World!");
    }
}
