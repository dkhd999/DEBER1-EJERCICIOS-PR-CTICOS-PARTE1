/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animales;

/**
 *
 * @author edg05
 */

public class Lobo extends Canino {
    private String atributo1;

    public Lobo(String nombre, String raza, String pelaje, int numDientes, String atributo1) {
        super(nombre, raza, pelaje, numDientes);
        this.atributo1 = atributo1;
    }

    public void ladra() {
        System.out.println("El lobo aúlla: ¡Auuuu!");
    }
}

