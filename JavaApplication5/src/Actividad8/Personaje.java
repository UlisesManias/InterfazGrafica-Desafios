/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actividad8;
import java.util.Random;
// Clase abstracta Personaje
public abstract class Personaje {
    protected String Nombre;
    protected int Vida;
    protected int Fuerza;
    protected int defensa;
    protected Arma arma;
    protected int bendiciones;
    
    Random random = new Random();
    
    public Personaje(String Nombre, int Vida, int Fuerza, int defensa,int bendiciones){
        this.Nombre = Nombre;
        this.Fuerza = Fuerza;
        this.Vida = Vida;
        this.defensa = defensa;
        this.bendiciones = bendiciones;
        this.arma = null; // ← Empieza sin arma
    }
    
    public boolean estaVivo(){
        return this.Vida > 0;
    }
    
    // ← TOSTRING MEJORADO
    @Override
    public String toString(){
        String armaInfo = (arma != null) ? " | Arma: " + arma.getNombre() : " | Sin arma";
        return "[ " + Nombre + " | Vida: " + Vida + " | Fuerza: " + Fuerza + 
               " | Defensa: "+ defensa + " | Bendiciones: " + bendiciones + "%" + armaInfo + " ]";
    }
    
   
    // ← GETTERS Y SETTERS ADICIONALES
    public String getNombre(){ return Nombre; }
    public int getVida(){ return Vida; }
    public void setVida(int vida){ this.Vida = vida; }
    public int getBendiciones(){ return bendiciones; }
    public void setBendiciones(int bendiciones){ this.bendiciones = Math.max(0, Math.min(100, bendiciones)); }
    public Arma getArma(){ return arma; }
    public void setArma(Arma arma){ this.arma = arma; }
    
    public void Atacar(Personaje enemigo){
        try {
            // Validar que el enemigo no sea null
            if (enemigo == null) {
                System.out.println("Error: No se puede atacar a un enemigo inexistente.");
                return;
            }
            
            boolean Critico = random.nextInt(100) < 20;
            boolean Parry = random.nextInt(100) < 10;
            
            int Dmg = this.Fuerza;
            if(Critico){
                Dmg *= 2;
                System.out.println(getNombre() + " hizo critico a " + enemigo.Nombre);
            }
            if(Parry){
                System.out.println(enemigo.getNombre() + " hace parry, evita el ataque!");
                return;
            }
            
            // Agregar danio del arma si la tiene
            if(this.arma != null){
                try {
                    Dmg += this.arma.getDanioExtra();
                    System.out.println(this.Nombre + " ataca con " + this.arma.getNombre() + "!");
                } catch (Exception e) {
                    System.out.println("Error al usar el arma: " + e.getMessage());
                    System.out.println(this.Nombre + " ataca sin arma!");
                }
            }
            
            // Calcular danio final considerando defensa
            int danioFinal = Math.max(0, Dmg - enemigo.defensa);
            enemigo.Vida -= danioFinal;
            
            System.out.println(this.Nombre + " causa " + danioFinal + " de danio a " + enemigo.Nombre);
            
            // Incrementar bendiciones/maldiciones en 10 puntos despues de cada ataque
            this.bendiciones = Math.min(100, this.bendiciones + 10);
            System.out.println(this.Nombre + " ha ganado 10% de poder! (Total: " + this.bendiciones + "%)");
            
            // Usar efecto especial del arma
            if(this.arma != null){
                try {
                    this.arma.usarEfectoEspecial(enemigo);
                } catch (Exception e) {
                    System.out.println("Error al usar efecto especial del arma: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("Error durante el ataque: " + e.getMessage());
        }
    }
    
     // ← METODOS ABSTRACTOS (las subclases los deben implementar)
    public abstract void invocarArma();
    public abstract void decidirAccion(Personaje enemigo);  
    
}
