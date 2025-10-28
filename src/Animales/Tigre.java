/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animales;

/**
 *
 * @author edg05
 */

public class Tigre extends Felino {
    public Tigre(String nombre, String raza, String pelaje, int numDientes) {
        super(nombre, raza, pelaje, numDientes);
    }

    public void gruñen() {
        System.out.println("El tigre gruñe: Grrr");
    }
}
