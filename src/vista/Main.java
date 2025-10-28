/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author edg05
 */

import Animales.Gato;
import Animales.Lobo;
import Animales.Perro;
import Animales.Tigre;
import figuras.Cuadrado;
import figuras.Circulo;

import familia.Abuelo;
import familia.Padre;
import familia.Nieto;
import familia.Bisnieto;

public class Main {
    public static void main(String[] args) {
        // 🔷 FIGURAS GEOMÉTRICAS
        Cuadrado cuadrado = new Cuadrado(4);
        Circulo circulo = new Circulo(3);

        System.out.println("FIGURAS GEOMÉTRICAS\n");

        System.out.println("Cuadrado");
        System.out.println("Área: " + cuadrado.calcularArea());
        System.out.println("Perímetro: " + cuadrado.calcularPerimetro());
        System.out.println();

        System.out.println("Círculo");
        System.out.println("Área: " + circulo.calcularArea());
        System.out.println("Perímetro: " + circulo.calcularPerimetro());
        System.out.println();

        // ========================================================
        // BLOQUE 2: PRUEBA DE FAMILIA
        // ========================================================
        System.out.println("--- FAMILIA ---");
        
        // Creamos los objetos en orden jerárquico
        Abuelo juan = new Abuelo("Juan", "Pérez", 70, "Calle Falsa 123", 1954);
        Padre luis = new Padre("Luis", "Pérez", 45, "Av. Siempre Viva 456", 1979, juan);
        Nieto carlos = new Nieto("Carlos", "Pérez", 20, "Casa de Luis", 2004, luis);
        Bisnieto ana = new Bisnieto("Ana", "Pérez", 2, "Casa de Carlos", 2023, carlos, "Juguete Favorito: Oso");

        // Llamamos al método imprimir() de cada uno
        juan.imprimir();
        System.out.println("--------------------");
        luis.imprimir();
        System.out.println("--------------------");
        carlos.imprimir();
        System.out.println("--------------------");
        ana.imprimir();
        System.out.println("--------------------\n");

        // 🐾 ANIMALES MAMÍFEROS
        Perro perro = new Perro("Firulais", "Pastor Alemán", "Corto", 42, "Doméstico");
        Lobo lobo = new Lobo("León", "Salvaje", "Espeso", 48, "Montaña");
        Gato gato = new Gato("Michi", "Siamés", "Suave", 30);
        Tigre tigre = new Tigre("Tigre Bengalí", "Salvaje", "Rayado", 60);

        System.out.println("ANIMALES MAMÍFEROS\n");

        System.out.println("Mamífero: " + perro.nombre);
        System.out.println("Raza: " + perro.raza);
        System.out.println("Pelaje: " + perro.pelaje);
        System.out.println("Dientes: " + perro.numDientes);
        perro.ladra();
        System.out.println();

        System.out.println("Mamífero: " + lobo.nombre);
        System.out.println("Raza: " + lobo.raza);
        System.out.println("Pelaje: " + lobo.pelaje);
        System.out.println("Dientes: " + lobo.numDientes);
        lobo.ladra();
        System.out.println();

        System.out.println("Mamífero: " + gato.nombre);
        System.out.println("Raza: " + gato.raza);
        System.out.println("Pelaje: " + gato.pelaje);
        System.out.println("Dientes: " + gato.numDientes);
        gato.maulla();
        System.out.println();

        System.out.println("Mamífero: " + tigre.nombre);
        System.out.println("Raza: " + tigre.raza);
        System.out.println("Pelaje: " + tigre.pelaje);
        System.out.println("Dientes: " + tigre.numDientes);
        tigre.gruñen();
        System.out.println();
    }
}
