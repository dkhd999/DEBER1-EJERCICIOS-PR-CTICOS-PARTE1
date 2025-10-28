/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animales;

/**
 *
 * @author edg05
 */

public class Mamifero {

    public String nombre;
    public String raza;
    public String pelaje;
    public int numDientes;

    public Mamifero(String nombre, String raza, String pelaje, int numDientes) {
        this.nombre = nombre;
        this.raza = raza;
        this.pelaje = pelaje;
        this.numDientes = numDientes;
    }

    public void imprimir() {
        System.out.println("Mamífero: " + nombre + ", Raza: " + raza + ", Pelaje: " + pelaje + ", Dientes: " + numDientes);
    }
}

