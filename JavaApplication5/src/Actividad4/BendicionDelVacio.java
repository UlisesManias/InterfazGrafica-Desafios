/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actividad4;

// Clase BendicionDelVacio
public class BendicionDelVacio {
    public Arma invocarArma(int porcentajeMaldicion) {
        if (porcentajeMaldicion >= 80) {
            return new Villano.HozMortifera();
        } else if (porcentajeMaldicion >= 50) {
            return new Villano.HozVenenosa();
        } else if (porcentajeMaldicion >= 30) {
            return new Villano.HozOxidada();
        }
        return null; // No puede invocar arma
    }
}
