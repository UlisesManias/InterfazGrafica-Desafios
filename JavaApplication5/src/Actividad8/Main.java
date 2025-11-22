/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Actividad8;
import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

// Clase principal del juego de batalla entre heroe y villano
// Gestiona la creacion de personajes, el flujo del juego, historial de batallas y reportes
public class Main {

    // Variables estaticas para el historial de batallas
    private static List<String> historialBatallas = new ArrayList<>();
    private static int numeroBatalla = 1;
    
    // Variables para el reporte final
    private static int vecesCastigoBendito = 0;
    private static int vecesLeviatan = 0;
    private static boolean leviatanInterrumpido = false;
    private static List<String> armasHeroe = new ArrayList<>();
    private static List<String> armasVillano = new ArrayList<>();
    
    // Variables para guardar danio real de ataques supremos
    private static List<Integer> daniosCastigoBendito = new ArrayList<>();
    private static List<Integer> daniosLeviatan = new ArrayList<>();

    public static void main(String[] args) {
       // TODO code application logic here
       Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        System.out.println("=== BIENVENIDO AL JUEGO DE BATALLA EPICA ===\n");
        
        // Crear personajes con validacion de apodos
        Heroe heroe = crearHeroe(scanner, random);
        Villano villano = crearVillano(scanner, random);
        
        System.out.println("\n=== CREACION DE PERSONAJES COMPLETADA ===");
        System.out.println("Los personajes estan listos para la batalla!\n");
        
        // Reiniciar variables para la nueva batalla
        reiniciarVariablesBatalla();
        
        // Iniciar la batalla
        int turnos = realizarBatalla(heroe, villano, random, scanner);
        
        // Determinar ganador y guardar en historial
        String ganador = determinarGanador(heroe, villano);
        guardarBatalla(heroe.getNombre(), villano.getNombre(), ganador, turnos);
        
        // Mostrar resultado final
        mostrarResultadoFinal(heroe, villano, ganador);
        
        // Generar reporte final
        generarReporteFinal(heroe, villano);
        
        // Mostrar historial de batallas
        mostrarHistorial();
        
        scanner.close();
    }
    
    // Reinicia todas las variables estaticas al comenzar una nueva batalla
    private static void reiniciarVariablesBatalla() {
        armasHeroe.clear();
        armasVillano.clear();
        vecesCastigoBendito = 0;
        vecesLeviatan = 0;
        leviatanInterrumpido = false;
        daniosCastigoBendito.clear();
        daniosLeviatan.clear();
        System.out.println("Variables de batalla reiniciadas para una nueva pelea epica!");
    }
    
    // Crea un heroe con validacion de apodo
    private static Heroe crearHeroe(Scanner scanner, Random random) {
        System.out.println("=== CREACION DEL HEROE ===");
        
        String apodoHeroe = validarApodo(scanner, "Heroe");
        
        int vidaHeroe = 0;
        int fuerzaHeroe = 0;
        int defensaHeroe = 0;
        
        // Validar entrada de vida con try-catch
        while (vidaHeroe <= 0) {
            try {
                System.out.println("Vida del Heroe (recomendado: 100-200):");
                vidaHeroe = scanner.nextInt();
                if (vidaHeroe <= 0) {
                    System.out.println("Error: La vida debe ser un numero positivo mayor a 0.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un numero valido para la vida.");
                scanner.nextLine(); // Limpiar buffer
                vidaHeroe = 0;
            }
        }
        
        // Validar entrada de fuerza con try-catch
        while (fuerzaHeroe <= 0) {
            try {
                System.out.println("Fuerza del Heroe (recomendado: 15-30):");
                fuerzaHeroe = scanner.nextInt();
                if (fuerzaHeroe <= 0) {
                    System.out.println("Error: La fuerza debe ser un numero positivo mayor a 0.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un numero valido para la fuerza.");
                scanner.nextLine(); // Limpiar buffer
                fuerzaHeroe = 0;
            }
        }
        
        // Validar entrada de defensa con try-catch
        while (defensaHeroe <= 0) {
            try {
                System.out.println("Defensa del Heroe (recomendado: 5-15):");
                defensaHeroe = scanner.nextInt();
                if (defensaHeroe <= 0) {
                    System.out.println("Error: La defensa debe ser un numero positivo mayor a 0.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un numero valido para la defensa.");
                scanner.nextLine(); // Limpiar buffer
                defensaHeroe = 0;
            }
        }
        
        int bendicionesHeroe = random.nextInt(71) + 30; // 30-100% bendiciones
        scanner.nextLine(); // Limpiar buffer
        
        try {
            Heroe heroe = new Heroe(apodoHeroe, vidaHeroe, fuerzaHeroe, defensaHeroe, bendicionesHeroe);
            System.out.println("Heroe creado exitosamente!");
            System.out.println(heroe);
            return heroe;
        } catch (Exception e) {
            System.out.println("Error al crear el heroe: " + e.getMessage());
            // Crear heroe con valores por defecto en caso de error
            System.out.println("Creando heroe con valores por defecto...");
            return new Heroe(apodoHeroe, 100, 20, 10, 50);
        }
    }
    
    // Crea un villano con validacion de apodo
    private static Villano crearVillano(Scanner scanner, Random random) {
        System.out.println("\n=== CREACION DEL VILLANO ===");
        
        String apodoVillano = validarApodo(scanner, "Villano");
        
        int vidaVillano = 0;
        int fuerzaVillano = 0;
        int defensaVillano = 0;
        
        // Validar entrada de vida con try-catch
        while (vidaVillano <= 0) {
            try {
                System.out.println("Vida del Villano (recomendado: 100-200):");
                vidaVillano = scanner.nextInt();
                if (vidaVillano <= 0) {
                    System.out.println("Error: La vida debe ser un numero positivo mayor a 0.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un numero valido para la vida.");
                scanner.nextLine(); // Limpiar buffer
                vidaVillano = 0;
            }
        }
        
        // Validar entrada de fuerza con try-catch
        while (fuerzaVillano <= 0) {
            try {
                System.out.println("Fuerza del Villano (recomendado: 15-30):");
                fuerzaVillano = scanner.nextInt();
                if (fuerzaVillano <= 0) {
                    System.out.println("Error: La fuerza debe ser un numero positivo mayor a 0.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un numero valido para la fuerza.");
                scanner.nextLine(); // Limpiar buffer
                fuerzaVillano = 0;
            }
        }

        // Validar entrada de defensa con try-catch
        while (defensaVillano <= 0) {
            try {
                System.out.println("Defensa del Villano (recomendado: 5-15):");
                defensaVillano = scanner.nextInt();
                if (defensaVillano <= 0) {
                    System.out.println("Error: La defensa debe ser un numero positivo mayor a 0.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un numero valido para la defensa.");
                scanner.nextLine(); // Limpiar buffer
                defensaVillano = 0;
            }
        }
        
        int bendicionesVillano = random.nextInt(71) + 30; // 30-100% bendiciones
        scanner.nextLine(); // Limpiar buffer
        
        try {
            Villano villano = new Villano(apodoVillano, vidaVillano, fuerzaVillano, defensaVillano, bendicionesVillano);
            System.out.println("Villano creado exitosamente!");
            System.out.println(villano);
            return villano;
        } catch (Exception e) {
            System.out.println("Error al crear el villano: " + e.getMessage());
            // Crear villano con valores por defecto en caso de error
            System.out.println("Creando villano con valores por defecto...");
            return new Villano(apodoVillano, 100, 20, 10, 50);
        }
    }
    
    // Valida que el apodo cumpla con los requisitos:
    // - Entre 3 y 10 caracteres
    // - Solo letras y espacios
    private static String validarApodo(Scanner scanner, String tipoPersonaje) {
        String apodo;
        boolean apodoValido = false;
        
        do {
            System.out.println("Apodo del " + tipoPersonaje + " (3-10 caracteres, solo letras y espacios):");
            apodo = scanner.nextLine().trim();
            
            // Validar longitud
            if (apodo.length() < 3 || apodo.length() > 10) {
                System.out.println("Error: El apodo debe tener entre 3 y 10 caracteres.");
                continue;
            }
            
            // Validar que solo contenga letras y espacios
            boolean soloLetrasYEspacios = apodo.matches("[a-zA-Z\\s]+");
            if (!soloLetrasYEspacios) {
                System.out.println("Error: El apodo solo puede contener letras y espacios.");
                continue;
            }
            
            apodoValido = true;
            
        } while (!apodoValido);
        
        System.out.println("Apodo '" + apodo + "' es valido!");
        return apodo;
    }
    
    // Realiza la batalla entre heroe y villano
    private static int realizarBatalla(Heroe heroe, Villano villano, Random random, Scanner scanner) {
        System.out.println("\n=== COMIENZA LA BATALLA EPICA! ===");
        System.out.println(heroe.getNombre() + " vs " + villano.getNombre() + "\n");
        
        boolean turnoHeroe = random.nextBoolean();
        int turno = 1;
        
        while (heroe.estaVivo() && villano.estaVivo()) {
            System.out.println("\n" + "=".repeat(30));
            System.out.println("           TURNO " + turno);
            System.out.println("=".repeat(30));
            
            if (turnoHeroe) {
                System.out.println("--- Turno de " + heroe.getNombre() + " ---");
                
                // Usar ataque supremo automaticamente si tiene 100% bendiciones
                if (heroe.getBendiciones() >= 100) {
                    System.out.println(heroe.getNombre() + " tiene 100% de bendiciones! Usando ataque supremo automaticamente!");
                    if (heroe.usarAtaqueSupremo(villano)) {
                        vecesCastigoBendito++;
                        // Guardar danio real del Castigo Bendito (50% de la vida del heroe antes del ataque)
                        int danioReal = heroe.getVida() * 2; // Si quedo con X vida, el danio fue 2X
                        daniosCastigoBendito.add(danioReal);
                    }
                } else {
                    heroe.decidirAccion(villano);
                    registrarArma(heroe);
                }
            } else {
                System.out.println("--- Turno de " + villano.getNombre() + " ---");
                
                // Usar ataque supremo automaticamente si tiene 100% bendiciones
                if (villano.getBendiciones() >= 100 && !villano.isLeviatanInvocado()) {
                    System.out.println(villano.getNombre() + " tiene 100% de maldiciones! Usando ataque supremo automaticamente!");
                    if (villano.invocarLeviatan()) {
                        vecesLeviatan++;
                    }
                } else {
                    villano.decidirAccion(heroe);
                    registrarArma(villano);
                }
            }
            
            // Mostrar estado actual
            System.out.println("\n--- Estado actual ---");
            System.out.println(heroe.getNombre() + ": " + heroe.getVida() + " vida | " + heroe.getBendiciones() + "% bendiciones");
            System.out.println(villano.getNombre() + ": " + villano.getVida() + " vida | " + villano.getBendiciones() + "% maldiciones");
            
            // Verificar si el Leviatan fue interrumpido
            if (villano.isLeviatanInvocado() && villano.getTurnosLeviatan() < 3 && !villano.estaVivo()) {
                leviatanInterrumpido = true;
            }
            
            turnoHeroe = !turnoHeroe;
            turno++;
            
            // Pausa super dramatica nashe
            System.out.println("...");
        }
        
        return turno - 1;
    }
    
    // Registra las armas utilizadas por cada personaje
    private static void registrarArma(Personaje personaje) {
        if (personaje.getArma() != null) {
            String armaInfo = personaje.getArma().getNombre();
            if (personaje instanceof Heroe) {
                armasHeroe.add(armaInfo);
            } else {
                armasVillano.add(armaInfo);
            }
        }
    }
    
    // Determina el ganador de la batalla
    private static String determinarGanador(Heroe heroe, Villano villano) {
        if (heroe.estaVivo()) {
            return heroe.getNombre();
        } else {
            return villano.getNombre();
        }
    }
    
    // Guarda una batalla en el historial usando StringBuilder
    private static void guardarBatalla(String nombreHeroe, String nombreVillano, String ganador, int turnos) {
        StringBuilder batalla = new StringBuilder();
        batalla.append("BATALLA #").append(numeroBatalla)
               .append(" - Heroe: ").append(nombreHeroe)
               .append(" | Villano: ").append(nombreVillano)
               .append(" | Ganador: ").append(ganador)
               .append(" | Turnos: ").append(turnos);
        
        historialBatallas.add(batalla.toString());
        
        // Mantener solo las ultimas 5 batallas
        if (historialBatallas.size() > 5) {
            historialBatallas.remove(0);
        }
        
        numeroBatalla++;
    }
    
    // Muestra el historial de batallas
    private static void mostrarHistorial() {
        if (historialBatallas.isEmpty()) {
            System.out.println("No hay batallas registradas aun.");
            return;
        }
        
        System.out.println("\n=== HISTORIAL DE BATALLAS ===");
        for (String batalla : historialBatallas) {
            System.out.println(batalla);
        }
    }
    
    // Muestra el resultado final de la batalla
    private static void mostrarResultadoFinal(Heroe heroe, Villano villano, String ganador) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("           RESULTADO FINAL");
        System.out.println("=".repeat(40));
        
        if (heroe.estaVivo()) {
            System.out.println(heroe.getNombre() + " ha triunfado sobre las fuerzas del mal!");
            System.out.println("La luz prevalece sobre la oscuridad!");
        } else {
            System.out.println(villano.getNombre() + " ha sumido el mundo en tinieblas!");
            System.out.println("La oscuridad se extiende por toda la tierra...");
        }
        
        System.out.println("\nEstadisticas finales:");
        System.out.println(heroe.getNombre() + ": " + heroe.getVida() + " vida restante");
        System.out.println(villano.getNombre() + ": " + villano.getVida() + " vida restante");
    }
    
    // Genera el reporte final completo de la batalla
    private static void generarReporteFinal(Heroe heroe, Villano villano) {
        StringBuilder reporte = new StringBuilder();
        
        reporte.append("\n").append("=".repeat(40)).append("\n");
        reporte.append("        REPORTE FINAL DE LA BATALLA\n");
        reporte.append("=".repeat(40)).append("\n");
        
        // Ranking de vida final
        reporte.append(String.format("Heroe: apodo %s - Vida final: %d\n", heroe.getNombre(), heroe.getVida()));
        reporte.append(String.format("Villano: apodo %s - Vida final: %d\n\n", villano.getNombre(), villano.getVida()));
        
        // Armas invocadas
        reporte.append("--- ARMAS INVOCADAS ---\n");
        reporte.append(heroe.getNombre()).append(": ");
        if (armasHeroe.isEmpty()) {
            reporte.append("Ninguna");
        } else {
            reporte.append(contarArmas(armasHeroe));
        }
        reporte.append("\n");
        
        reporte.append(villano.getNombre()).append(": ");
        if (armasVillano.isEmpty()) {
            reporte.append("Ninguna");
        } else {
            reporte.append(contarArmas(armasVillano));
        }
        reporte.append("\n\n");
        
        // Ataques especiales
        reporte.append("--- ATAQUES ESPECIALES ---\n");
        if (vecesCastigoBendito > 0) {
            // Mostrar danio real de cada uso del Castigo Bendito
            for (int i = 0; i < daniosCastigoBendito.size(); i++) {
                reporte.append(heroe.getNombre()).append(" activo \"Castigo Bendito\" → ").append(daniosCastigoBendito.get(i)).append(" de danio");
                if (i < daniosCastigoBendito.size() - 1) {
                    reporte.append("\n");
                }
            }
            reporte.append("\n");
        }
        
        if (vecesLeviatan > 0) {
            if (leviatanInterrumpido) {
                reporte.append(villano.getNombre()).append(" invoco \"Leviatan del Vacio\" (interrumpido en turno ").append(villano.getTurnosLeviatan()).append(")\n");
            } else {
                reporte.append(villano.getNombre()).append(" invoco \"Leviatan del Vacio\" → ").append(vecesLeviatan).append(" vez(es)\n");
            }
        }
        
        if (vecesCastigoBendito == 0 && vecesLeviatan == 0) {
            reporte.append("Ningun ataque supremo fue utilizado\n");
        }
        reporte.append("\n");
        
        // Historial reciente
        reporte.append("--- HISTORIAL RECIENTE ---\n");
        if (historialBatallas.isEmpty()) {
            reporte.append("No hay batallas anteriores registradas\n");
        } else {
            for (String batalla : historialBatallas) {
                reporte.append(batalla).append("\n");
            }
        }
        
        reporte.append("=".repeat(40));
        
        System.out.println(reporte.toString());
    }
    
    // Cuenta las armas utilizadas por un personaje usando HashMap para mayor eficiencia
    private static String contarArmas(List<String> armas) {
        try {
            if (armas == null || armas.isEmpty()) return "Ninguna";
            
            // Usar HashMap para calcular frecuencias de forma eficiente
            Map<String, Integer> frecuenciaArmas = new HashMap<>();
            for (String arma : armas) {
                if (arma != null) {
                    // Si la arma ya existe, incrementar contador
                    // Si no existe, crear nueva entrada con valor 1
                    frecuenciaArmas.put(arma, frecuenciaArmas.getOrDefault(arma, 0) + 1);
                }
            }
            
            if (frecuenciaArmas.isEmpty()) return "Ninguna";
            
            // Construir string con StringBuilder
            StringBuilder resultado = new StringBuilder();
            boolean primerArma = true;
            
            for (Map.Entry<String, Integer> entrada : frecuenciaArmas.entrySet()) {
                if (!primerArma) {
                    resultado.append(", ");
                }
                resultado.append(entrada.getKey()).append(" (").append(entrada.getValue()).append(")");
                primerArma = false;
            }
            
            return resultado.toString();
        } catch (Exception e) {
            System.out.println("Error al contar armas: " + e.getMessage());
            return "Error al contar";
        }
    }
}