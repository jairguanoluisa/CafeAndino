package ec.edu.espoch.cafeandino.clases;

public class Cliente {
    // Atributos según UML
    public int identificador;
    public String nombre;
    public String direccion;
    public String RUC;
    
    // Atributo de la historia
    public int puntosFidelidad; 
    
    // Constructor según UML
    public Cliente(int identificador, String nombre, String direccion, String RUC) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.direccion = direccion;
        this.RUC = RUC;
        this.puntosFidelidad = 0; // Inicializamos los puntos
    }
    
    // Métodos (se añade el de la historia)
    /**
     * Simula la adición de puntos al programa de fidelidad.
     */
    public void agregarPuntos(int puntos) {
        this.puntosFidelidad += puntos;
        System.out.println("-> [Fidelidad] Cliente " + nombre + " ganó " + puntos + " puntos. Total: " + puntosFidelidad);
    }
}
