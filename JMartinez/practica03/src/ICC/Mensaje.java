/*
*La clase  Mensaje va a permitir ser la plantilla para representar cada recado de la clase Contestadora
*

*@author Jafet Martinez Jose 

*@version 1.0

*@date 07 de Diciembre del 2026
*/

/**
 * Clase que representa un mensaje de la contestadora.
 */
public class Mensaje {

    // Atributos

    /** Cuerpo del mensaje. */
    private String contenido;

    /** Indica si el mensaje ya fue escuchado. */
    private boolean escuchado;

    /**
     * Constructor que crea un mensaje.
     */
    public Mensaje(String contenido) {
        this.contenido = contenido;
        this.escuchado = false;
    }

    /**
     * Constructor que crea un mensaje vacío.
     */
    public Mensaje() {
        this.contenido = "";
        this.escuchado = false;
    }

    // Métodos de acceso

    /**
     * Devuelve el contenido del mensaje.
     */
    public String obtenerContenido() {
        return contenido;
    }

    /**
     * Verifica si el mensaje ya fue escuchado.
     */
    public boolean fueEscuchado() {
        return escuchado;
    }

    // Métodos modificadores

    /**
     * Modifica el contenido del mensaje.
     */
    public void asignarContenido(String contenido) {
        this.contenido = contenido;
    }

    /**
     * Modifica el estado de escucha del mensaje.
     */
    public void asignarEscuchado(boolean escuchado) {
        this.escuchado = escuchado;
    }

    /**
     * Reproduce el mensaje devolviendo su contenido y marcándolo como escuchado.
     */
    public String escuchar() {
        this.escuchado = true;
        return contenido;
    }
}




