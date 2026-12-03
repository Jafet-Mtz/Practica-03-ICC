import java.util.Scanner;

/*
*Clase que representa una contestadora telefónica.
*

*@author Jafet Martinez Jose 

*@version 1.0

*@date 07 de Diciembre del 2026
*/

public class Contestadora {

    // Atributos

    /** Arreglo para guardar los mensajes. */
    private Mensaje[] mensajes;

    // Constructores

    /**
     * Constructor por omisión que crea una contestadora con capacidad para 10 mensajes.
     */
    public Contestadora() {
        this.mensajes = new Mensaje[10];
    }

    /**
     * Constructor que crea una contestadora con una capacidad dada.
     */
    public Contestadora(int capacidad) {
        this.mensajes = new Mensaje[capacidad];
    }

    // Métodos

    /**
     * Agrega un mensaje nuevo en la primera casilla disponible o ya escuchada.
     * Si no hay espacio disponible, imprime un aviso en pantalla.
     */
    public void agregarMensaje(Mensaje m) {
        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] == null || mensajes[i].fueEscuchado()) {
                mensajes[i] = m;
                return;
            }
        }
        System.out.println("La Contestadora está llena!");
    }

    /**
     * Muestra en pantalla el mensaje más reciente que no haya sido escuchado.
     * Si no hay mensajes sin escuchar, lo indica en la talla.
     */
    public void escucharMensaje() {
        for (int i = mensajes.length - 1; i >= 0; i--) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                System.out.println("Mensaje " + (i + 1) + ": " + mensajes[i].escuchar());
                return;
            }
        }
        System.out.println("No hay Mensajes");
    }

    /**
     * Muestra en pantalla todos los mensajes no nulos que no hayan sido escuchados,
     * indicando al final cuántos se leyeron.
     */
    public void escucharMensajes() {
        int contador = 0;
        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                contador++;
                System.out.println("Mensaje " + contador + ": " + mensajes[i].escuchar());
            }
        }
        if (contador > 0) {
            System.out.println(contador + " mensaje(s) escuchados");
        } else {
            System.out.println("No hay Mensajes");
        }
    }

    /**
     * Método principal con el menú interactivo de la contestadora.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Contestadora contestadora = new Contestadora();
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("Contestadora");
            System.out.println("1. Agregar mensaje");
            System.out.println("2. Revisar mensaje reciente");
            System.out.println("3. Revisar mensajes");
            System.out.println("4. Salir");
            System.out.print("Seleccione la opcion --> ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpia el salto de línea pendiente

            switch (opcion) {
                case 1:
                    System.out.print("Introduce Mensaje --> ");
                    String texto = sc.nextLine();
                    contestadora.agregarMensaje(new Mensaje(texto));
                    break;
                case 2:
                    contestadora.escucharMensaje();
                    break;
                case 3:
                    contestadora.escucharMensajes();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }
        sc.close();
    }
}