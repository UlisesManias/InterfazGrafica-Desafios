/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actividad4;

// Clase BendicionCelestial
public class BendicionCelestial {
    public Arma invocarArma(int porcentajeBendicion) {
        if (porcentajeBendicion >= 80) {
            return new Heroe.EspadaCelestial();
        } else if (porcentajeBendicion >= 50) {
            return new Heroe.EspadaSagrada();
        } else if (porcentajeBendicion >= 30) {
            return new Heroe.EspadaSimple();
        }
        return null; // No puede invocar arma
    }
}
