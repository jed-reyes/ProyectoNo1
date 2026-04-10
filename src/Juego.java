import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class Juego {
  private tablero tablero;
  private Scanner teclado;
      private jugador jugador1;
      private jugador jugador2;
      private jugador jugadorActual;
      //constructor
    public Juego(){
        teclado = new Scanner(System.in);
        tablero = new tablero();
        System.out.println("1. Nuevo juego");
        System.out.println("2. Cargar partida");
        int opcion = teclado.nextInt();
        teclado.nextLine();
        if (opcion == 2) {
            cargarPartida();
        return;
        }
    tablero = new tablero();
        tablero = new tablero();
        teclado = new Scanner(System.in);
        System.out.print("Nombre jugador 1: ");
        String nombre1 = teclado.nextLine();
        System.out.print("Simbolo jugador 1: ");
        char s1 = teclado.nextLine().charAt(0);
        System.out.print("Nombre jugador 2: ");
        String nombre2 = teclado.nextLine();
        System.out.print("Simbolo jugador 2: ");
        char s2 = teclado.nextLine().charAt(0);
        jugador1 = new jugador(nombre1, s1);
        jugador2 = new jugador(nombre2, s2);
        jugadorActual = jugador1;
    }
    public void jugar() {
        boolean jugando = true;
        while (jugando) {
            tablero.mostrar();
            System.out.println("\nTurno de: "
            + jugadorActual.getNombre()
             + " (" + jugadorActual.getSimbolo() + ")");
            System.out.println("1. Colocar ficha");
            System.out.println("2. Guardar partida");
            System.out.println("3. Reiniciar partida");
            System.out.println("4. Salir");

            int opcion = teclado.nextInt();
            switch (opcion) {
                case 1: {
                    System.out.println("Fila:");
                    int fila = teclado.nextInt();
                    System.out.println("Columna:");
                    int columna = teclado.nextInt();
                    boolean colocado =
                        tablero.colocarFicha(
                          fila,
                          columna,
                          jugadorActual.getSimbolo());
                   if (colocado) {
                        if (tablero.verificarGanador(
                           fila,
                           columna,
                            jugadorActual.getSimbolo())) {
                            tablero.mostrar();
                            System.out.println("================================");
                            System.out.println("GANADOR: " + jugadorActual.getNombre());
                            System.out.println("SIMBOLO: " + jugadorActual.getSimbolo());
                          jugando = false;
                        } else {
                         cambiarTurno();
                        }
                    }
                    break;
                }
                case 2:
                  guardarPartida();
                  break;
                case 3:
                  reiniciarPartida();
                 break;
                case 4:
                System.out.println("Saliendo del juego...");
                 jugando = false;
                  break;
                default:
                System.out.println("Opción inválida");
            }
        }
    }
    private void cambiarTurno(){
if (jugadorActual == jugador1){
    jugadorActual = jugador2;
}else {
    jugadorActual = jugador1;
}
    }
    public void guardarPartida() {
        try {
            FileWriter writer = new FileWriter("partida.txt");
            // jugadores
            writer.write(jugador1.getNombre() + "," +
            jugador1.getSimbolo() + "\n");
           writer.write(jugador2.getNombre() + "," +
            jugador2.getSimbolo() + "\n");
            // turno actual
            writer.write(jugadorActual.getSimbolo() + "\n");
            // tablero
            char[][] matriz = tablero.getMatriz();
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    writer.write(matriz[i][j]);
                }
                writer.write("\n");
            }
            writer.close();
            System.out.println("Partida guardada correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar la partida.");
        }
    }
    public void cargarPartida() {
        try {
            BufferedReader reader = new BufferedReader(
             new FileReader("partida.txt"));
            // leer jugadores
            String linea1 = reader.readLine();
            String[] datos1 = linea1.split(",");
            String linea2 = reader.readLine();
            String[] datos2 = linea2.split(",");
            jugador1 = new jugador(datos1[0],
              datos1[1].charAt(0));
            jugador2 = new jugador(datos2[0],
             datos2[1].charAt(0));
            /* turno actual*/
            char turno = reader.readLine().charAt(0);

            if (turno == jugador1.getSimbolo())
                jugadorActual = jugador1;
            else
                jugadorActual = jugador2;
            /* Aqui leemos el tablero */
            char[][] nuevaMatriz = new char[10][10];
            for (int i = 0; i < 10; i++) {
                String fila = reader.readLine();

                for (int j = 0; j < 10; j++) {
                    nuevaMatriz[i][j] = fila.charAt(j);
                }
            }
            tablero.setMatriz(nuevaMatriz);
            reader.close();
            System.out.println("Partida cargada correctamente.");
        } catch (IOException e) {
            System.out.println("No se pudo cargar la partida.");
        }
    }
    public void reiniciarPartida() {
        tablero.inicializar();   // limpia matriz
        jugadorActual = jugador1; // empieza jugador 1
        System.out.println("Partida reiniciada.");
    }
    public void iniciar() {
    }
}
/*       Josue Emanuel David Reyes Yuman
   Carnet 7690-25-10867                   */