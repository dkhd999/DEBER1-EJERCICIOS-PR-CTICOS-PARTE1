/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animales;

/**
 *
 * @author edg05
 */

public class Gato extends Felino {
    public Gato(String nombre, String raza, String pelaje, int numDientes) {
        super(nombre, raza, pelaje, numDientes);
    }

    public void maulla() {
        System.out.println("El gato maúlla: Miau");
    }
}
