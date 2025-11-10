package com.ucompensar;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import javax.swing.JOptionPane;
 
// Clase que representa a un jugador del juego
class Jugador {
 
    private String nombre;
    private int puntos;
 
    // Constructor que inicializa el nombre y los puntos del jugador
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntos = 0;
    }
 
    public String getNombre() {
        return nombre;
    }
 
    public int getPuntos() {
        return puntos;
    }
 
    // Método para sumar un punto al jugador
    public void sumarPunto() {
        puntos++;
    }
}
 
class Memoria {
 
    // Arreglo con los valores que estarán ocultos bajo las "tapas"
    private String[] valores = {"Gato", "Perro", "Sol", "Luna", "Flor", "Casa", "Arbol", "Carro"};
    private String[] tablero;         // Arreglo que representa el tablero mezclado
    private boolean[] descubiertas;   // Indica qué posiciones han sido descubiertas
    private Jugador[] jugadores;      // Arreglo de jugadores
    private int turno;                // Indica el turno actual (0 o 1)
 
    // Constructor que inicializa el juego, mezcla el tablero y crea los jugadores
    public Memoria(String nombreJ1) {
        // Duplica los valores para hacer pares y los mezcla aleatoriamente
        tablero = new String[valores.length * 2];
        descubiertas = new boolean[tablero.length];
        jugadores = new Jugador[2];
        jugadores[0] = new Jugador(nombreJ1);
        turno = 0;
 
        // Copia los valores dos veces al tablero para formar pares
        for (int i = 0; i < valores.length; i++) {
            tablero[i] = valores[i];
            tablero[i + valores.length] = valores[i];
        }
        // Mezcla el tablero
        List<String> tempList = Arrays.asList(tablero);
        Collections.shuffle(tempList);
        tablero = tempList.toArray(new String[0]);
    }
 
    // Muestra el tablero por consola, revelando solo las posiciones descubiertas
    public void mostrarTablero() {
        StringBuilder sb = new StringBuilder();
        sb.append(" TABLERO DE MEMORIA\n\n");
        for (int i = 0; i < tablero.length; i++) {
            if (descubiertas[i]) {
                //System.out.printf("[%s] ", tablero[i]);
                sb.append("[").append(tablero[i]).append("] ");
            } else {
                //System.out.printf("[%d] ", i);
                sb.append("[").append(i).append("] ");
            }
            // Salto de línea cada 4 elementos para mejor visualización
            if ((i + 1) % 4 == 0) {
                //System.out.println();
                sb.append("\n");
            }
        }
 
        JOptionPane.showMessageDialog(null, sb.toString(), "Memory Match", JOptionPane.INFORMATION_MESSAGE);
    }
 
    // Método que ejecuta el turno de un jugador, pide posiciones y verifica si encontró un par
    public void jugarTurno() {
        Jugador actual = jugadores[turno];
        System.out.println("\nTurno de " + actual.getNombre());
        mostrarTablero();
        int primera, segunda;
        // Pedir la primera tapa hasta que sea válida y no descubierta
        while (true) {
            System.out.print("Selecciona la primera tapa: ");
            //primera = sc.nextInt();
            primera = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la posicion 1"));
            if (primera >= 0 && primera < tablero.length && !descubiertas[primera]) {
                break;
            }
            JOptionPane.showMessageDialog(null, "Posicion Invalida");
            System.out.println("Posición inválida.");
        }
        descubiertas[primera] = true;
        mostrarTablero();
        // Pedir la segunda tapa hasta que sea válida, no descubierta y diferente a la primera
        while (true) {
            System.out.print("Selecciona la segunda tapa: ");
            //segunda = sc.nextInt();
            segunda = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la posicion 2"));
            if (segunda >= 0 && segunda < tablero.length && segunda != primera && !descubiertas[segunda]) {
                break;
            }
            System.out.println("Posición inválida.");
        }
        descubiertas[segunda] = true;
        mostrarTablero();
 
        // Verifica si ambas posiciones tienen el mismo valor
        if (tablero[primera].equals(tablero[segunda])) {
            System.out.println("¡Es un par!");
            actual.sumarPunto(); // Suma punto si encontró pareja
        } else {
            System.out.println("No es un par.");
            // Si no es par, las vuelve a cubrir y cambia de turno
            descubiertas[primera] = false;
            descubiertas[segunda] = false;
            turno = 1 - turno;
        }
    }
 
    // Método que verifica si el juego terminó (todas las tapas descubiertas)
    public boolean terminado() {
        for (boolean d : descubiertas) {
            if (!d) {
                return false;
            }
        }
        return true;
    }
 
    // Muestra los puntajes actuales de ambos jugadores
    public void mostrarPuntajes() {
        System.out.println("\nPuntajes:");
        for (Jugador j : jugadores) {
            System.out.println(j.getNombre() + ": " + j.getPuntos());
        }
    }
 
    // Muestra el ganador al finalizar el juego
    public void mostrarGanador() {
        if (jugadores[0].getPuntos() > jugadores[1].getPuntos()) {
            System.out.println("¡Gana " + jugadores[0].getNombre() + "!");
        } else if (jugadores[0].getPuntos() < jugadores[1].getPuntos()) {
            System.out.println("¡Gana " + jugadores[1].getNombre() + "!");
        } else {
            System.out.println("¡Empate!");
        }
    }
}
 
public class Principal {
 
    // Método main que inicia el juego, pide los nombres y controla el bucle principal
    public static void main(String[] args) {
        //teclado.nextLine();
        // System.out.print("Nombre del jugador 1: ");
        // String j1 = teclado.nextLine();
        // System.out.print("Nombre del jugador 2: ");
        // String j2 = teclado.nextLine();
        //Scanner teclado = new Scanner(System.in);
        mostrarOpciones();
        String j1 = JOptionPane.showInputDialog("Ingrese el nombre del jugador 1:");
        Memoria juego = new Memoria(j1);
 
        // Bucle principal: se juega hasta que se descubran todas las tapas
        while (!juego.terminado()) {
            //juego.jugarTurno(teclado);
            juego.jugarTurno();
            juego.mostrarPuntajes();
        }
        System.out.println("\n¡Juego terminado!");
        juego.mostrarPuntajes();
        juego.mostrarGanador();
        //teclado.close();
    }
 
    public static void mostrarTitulo() {
        System.out.println("""
                           | ----------------------------------------------------------------------------------------- |
                           |                                           MEMORY MATCH                                    |
                           | ----------------------------------------------------------------------------------------- |
                           | Bienvenidos a Memory Match el juego para divertirte y ejercitar tu mente                  |
                           |------------------------------------------------------------------------------------------ |
                           | Presiona Enter para iniciar el juego de Memory Match...                                   |
                           |------------------------------------------------------------------------------------------ |
                           """);
    }
 
    public static void mostrarOpciones() {
        String[] opciones = {"Iniciar juego", "Instrucciones", "Salir"};
        int opcion = JOptionPane.showOptionDialog(null,
                " Bienvenido a MEMORY MATCH\n\nUn juego para divertirte y ejercitar tu memoria. \n\nQue deseas hacer?",
                "Menu Principal",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );
 
        switch (opcion) {
            case 0:
                iniciarJuego();
                break;
            case 1:
                mostrarInstrucciones();
                break;
            case 2:
                salirJuego();
                break;
            default:
                System.out.println("Opcion invalida por favor digite una opcion valida");
        }
    }
 
    public static void iniciarJuego() {
        String jugador1 = JOptionPane.showInputDialog("Nombre del jugador 1:");
 
        JOptionPane.showMessageDialog(
                null,
                "Jugadores:\n1. " + jugador1 + "\n\n¡Comencemos el juego!"
        );
    }
 
    public static void mostrarInstrucciones() {
        JOptionPane.showMessageDialog(
                null,
                "INSTRUCCIONES:\n\n"
                + "1. Elige dos posiciones del tablero.\n"
                + "2. Si coiciden, ganas un punto.\n"
                + "3. Si no, es turno del otro jugador.\n"
                + "4. Gana quien tenga mas parejas al final.\n\n"
                + "¡Suerte!"
        );
    }
 
    public static void salirJuego() {
        JOptionPane.showMessageDialog(
                null,
                "Saliendo del juego..."
        );
    }
}