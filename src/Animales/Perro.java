/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animales;

/**
 *
 * @author edg05
 */

public class Perro extends Canino {
    private String atributo1;

    public Perro(String nombre, String raza, String pelaje, int numDientes, String atributo1) {
        super(nombre, raza, pelaje, numDientes);
        this.atributo1 = atributo1;
    }

    public void ladra() {
        System.out.println("El perro ladra: ¡Guau!");
    }
}
