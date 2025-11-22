/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actividad4;

// Clase abstracta Arma
public abstract class Arma {
    protected String nombre;
    protected int danioExtra;

    public Arma(String nombre, int danioExtra) {
        this.nombre = nombre;
        this.danioExtra = danioExtra;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDanioExtra() {
        return danioExtra;
    }

    // Efecto propio del arma (veneno, cura, buff, etc.)
    public abstract void usarEfectoEspecial(Personaje objetivo);
}
