/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actividad5;
// Clase Heroe
public class Heroe extends Personaje{
   public Heroe(String Nombre, int Vida, int Fuerza, int defensa, int bendiciones){
        super(Nombre, Vida, Fuerza, defensa, bendiciones);
    }
   
   @Override
public void invocarArma(){
    if(this.arma == null){
        BendicionCelestial bendicion = new BendicionCelestial();
        this.arma = bendicion.invocarArma(this.bendiciones);
        
        if(this.arma != null){
            System.out.println(this.Nombre + " invoca: " + this.arma.getNombre() + "!");
        } else {
            System.out.println(this.Nombre + " no tiene suficientes bendiciones para invocar un arma.");
        }
    } else {
        System.out.println(this.Nombre + " ya tiene un arma: " + this.arma.getNombre());
    }
}
    
    @Override
    public void decidirAccion(Personaje enemigo){
        // Estrategia: Si no tiene arma y puede invocar una, la invoca. Si no, ataca.
        if(this.arma == null && this.bendiciones >= 30){
            invocarArma();
        } else {
            Atacar(enemigo);
        }
    }
    
    // ================= ATAQUE SUPREMO DEL HEROE =================
    
    // Ataque supremo del heroe: "Castigo Bendito"
    public boolean usarAtaqueSupremo(Personaje enemigo) {
        try {
            if (enemigo == null) {
                System.out.println("Error: No se puede usar ataque supremo contra un enemigo inexistente.");
                return false;
            }
            
            if (this.bendiciones >= 100) {
                // Prevenir division por cero
                int danioSupremo = (this.Vida > 0) ? this.Vida / 2 : 0;
                
                try {
                    enemigo.setVida(enemigo.getVida() - danioSupremo);
                } catch (Exception e) {
                    System.out.println("Error al aplicar danio: " + e.getMessage());
                    return false;
                }
                
                System.out.println("CASTIGO BENDITO!!!");
                System.out.println(this.Nombre + " canaliza toda su energia divina!");
                System.out.println("El poder celestial desciende sobre " + enemigo.getNombre() + "!");
                System.out.println("Danio infligido: " + danioSupremo + " puntos!");
                System.out.println(enemigo.getNombre() + " ahora tiene " + enemigo.getVida() + " puntos de vida.");
                
                // Consumir todas las bendiciones despues del ataque supremo
                this.bendiciones = 0;
                System.out.println(this.Nombre + " ha agotado todas sus bendiciones divinas!");
                
                return true;
            } else {
                System.out.println(this.Nombre + " no tiene suficientes bendiciones para usar el ataque supremo.");
                System.out.println("Bendiciones necesarias: 100% | Bendiciones actuales: " + this.bendiciones + "%");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Error durante el ataque supremo: " + e.getMessage());
            return false;
        }
    }
    
    // ================= CLASES INTERNAS: ARMAS DEL HEROE =================
    
    public static class EspadaSimple extends Arma {
        public EspadaSimple() {
            super("Espada Simple", 15);
        }

        @Override
        public void usarEfectoEspecial(Personaje objetivo) {
            System.out.println("La Espada Simple brilla con luz divina!");
        }
    }
    
    public static class EspadaSagrada extends Arma {
        public EspadaSagrada() {
            super("Espada Sagrada", 25);
        }

        @Override
        public void usarEfectoEspecial(Personaje objetivo) {
            System.out.println("¡La Espada Sagrada emite luz curativa!");
            System.out.println("El heroe recupera energia vital!");
        }
    }
    
    public static class EspadaCelestial extends Arma {
        public EspadaCelestial() {
            super("Espada Celestial", 35);
        }

        @Override
        public void usarEfectoEspecial(Personaje objetivo) {
            System.out.println("¡¡¡LA ESPADA CELESTIAL DESATA PODER DIVINO!!!");
            System.out.println("Efectos: Danio devastador + curacion + bendicion defensiva!");
        }
    }
}
