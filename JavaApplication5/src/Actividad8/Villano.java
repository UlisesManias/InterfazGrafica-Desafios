/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Actividad8;

// Clase Villano
public class Villano extends Personaje {
    public Villano(String Nombre, int Vida, int Fuerza, int defensa, int bendiciones){
        super(Nombre, Vida, Fuerza, defensa, bendiciones);
    }
    
    @Override
public void invocarArma(){
    if(this.arma == null){
        BendicionDelVacio bendicion = new BendicionDelVacio();
        this.arma = bendicion.invocarArma(this.bendiciones);
        
        if(this.arma != null){
            System.out.println(this.Nombre + " invoca: " + this.arma.getNombre() + "!");
        } else {
            System.out.println(this.Nombre + " no tiene suficientes maldiciones para invocar un arma.");
        }
    } else {
        System.out.println(this.Nombre + " ya tiene un arma: " + this.arma.getNombre());
    }
}
    // Variable para controlar el Leviatan del Vacio
    private int turnosLeviatan = 0; // 0 = no invocado, 1-3 = invocandose, 4+ = listo
    private boolean leviatanInvocado = false;
    
    @Override
    public void decidirAccion(Personaje enemigo){
        // Si el Leviatan esta siendo invocado, continuar la invocacion
        if (leviatanInvocado && turnosLeviatan < 3) {
            continuarInvocacionLeviatan();
            return;
        }
        
        // Si el Leviatan esta listo, ejecutarlo
        if (leviatanInvocado && turnosLeviatan >= 3) {
            ejecutarLeviatan(enemigo);
            return;
        }
        
        // Estrategia normal: Si no tiene arma y puede invocar una, la invoca. Si no, ataca.
        if(this.arma == null && this.bendiciones >= 30){
            invocarArma();
        } else {
            Atacar(enemigo);
        }
    }
    
    // ================= ATAQUE SUPREMO DEL VILLANO =================
    
    // Ataque supremo del villano: "Leviatan del Vacio"
    public boolean invocarLeviatan() {
        try {
            if (this.bendiciones >= 100 && !leviatanInvocado) {
                leviatanInvocado = true;
                turnosLeviatan = 1;
                
                System.out.println("INVOCACION DEL LEVIATAN DEL VACIO!!!");
                System.out.println(this.Nombre + " comienza a canalizar las fuerzas del abismo!");
                System.out.println("El Leviatan se esta materializando... (Turno 1/3)");
                System.out.println("Las aguas se vuelven turbulentas y la oscuridad se intensifica...");
                
                // Consumir todas las maldiciones despues de iniciar la invocacion
                this.bendiciones = 0;
                System.out.println(this.Nombre + " ha agotado todas sus maldiciones del vacio!");
                
                return true;
            } else if (leviatanInvocado) {
                System.out.println(this.Nombre + " ya esta invocando al Leviatan del Vacio!");
                return false;
            } else {
                System.out.println(this.Nombre + " no tiene suficientes maldiciones para invocar al Leviatan.");
                System.out.println("Maldiciones necesarias: 100% | Maldiciones actuales: " + this.bendiciones + "%");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Error durante la invocacion del Leviatan: " + e.getMessage());
            return false;
        }
    }
    
    // Continua la invocacion del Leviatan (turnos 1-3)
    private void continuarInvocacionLeviatan() {
        turnosLeviatan++;
        
        if (turnosLeviatan == 2) {
            System.out.println("El Leviatan se acerca! (Turno 2/3)");
            System.out.println("Las sombras se alargan y el viento aulla con furia...");
        } else if (turnosLeviatan == 3) {
            System.out.println("EL LEVIATAN ESTA AQUI!!! (Turno 3/3)");
            System.out.println("Una criatura gigantesca emerge de las profundidades del vacio!");
            System.out.println("Esta listo para atacar en el proximo turno...");
        }
    }
    
    // Ejecuta el ataque del Leviatan (despues de 3 turnos)
    private void ejecutarLeviatan(Personaje enemigo) {
        try {
            if (enemigo == null) {
                System.out.println("Error: El Leviatan no puede atacar a un enemigo inexistente.");
                return;
            }
            
            int danioSupremo = enemigo.getVida(); // 100% de la vida actual del heroe
            
            System.out.println("EL LEVIATAN DEL VACIO ATACA!!!");
            System.out.println("La criatura gigantesca desata su furia sobre " + enemigo.getNombre() + "!");
            System.out.println("Olas gigantescas y tentaculos se abalanzan!");
            System.out.println("Danio infligido: " + danioSupremo + " puntos!");
            
            try {
                enemigo.setVida(0); // El heroe queda con 0 vida
            } catch (Exception e) {
                System.out.println("Error al aplicar danio del Leviatan: " + e.getMessage());
            }
            
            System.out.println(enemigo.getNombre() + " ha sido derrotado por el poder del Leviatan!");
            System.out.println("El Leviatan regresa a las profundidades del vacio...");
            
            // Resetear variables
            leviatanInvocado = false;
            turnosLeviatan = 0;
        } catch (Exception e) {
            System.out.println("Error durante la ejecucion del Leviatan: " + e.getMessage());
            // Resetear variables en caso de error
            leviatanInvocado = false;
            turnosLeviatan = 0;
        }
    }
    
    // Getters para el control del Leviatan
    public boolean isLeviatanInvocado() { return leviatanInvocado; }
    public int getTurnosLeviatan() { return turnosLeviatan; }
    
    // ================= CLASES INTERNAS: ARMAS DEL VILLANO =================
    
    public static class HozOxidada extends Arma {
        public HozOxidada() {
            super("Hoz Oxidada", 12);
        }

        @Override
        public void usarEfectoEspecial(Personaje objetivo) {
            System.out.println("La Hoz Oxidada infecta las heridas con oxido maligno!");
            objetivo.setVida(objetivo.getVida() - 5);
            System.out.println(objetivo.getNombre() + " sufre 5 puntos de danio por infeccion!");
        }
    }
    
    public static class HozVenenosa extends Arma {
        public HozVenenosa() {
            super("Hoz Venenosa", 20);
        }

        @Override
        public void usarEfectoEspecial(Personaje objetivo) {
            System.out.println("¡La Hoz Venenosa inyecta toxinas letales!");
            objetivo.setVida(objetivo.getVida() - 8);
            System.out.println(objetivo.getNombre() + " esta ENVENENADO! Pierde 8 puntos de vida!");
        }
    }
    
    public static class HozMortifera extends Arma {
        public HozMortifera() {
            super("Hoz Mortifera", 30);
        }

        @Override
        public void usarEfectoEspecial(Personaje objetivo) {
            System.out.println("LA HOZ MORTIFERA DESATA MUERTE Y CAOS!!!");
            objetivo.setVida(objetivo.getVida() - 15);
            System.out.println(objetivo.getNombre() + " sufre 15 puntos de danio por veneno letal!");
            System.out.println("El villano absorbe energia vital del enemigo!");
        }
    }
}
