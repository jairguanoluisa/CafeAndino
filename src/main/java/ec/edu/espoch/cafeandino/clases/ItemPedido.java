package ec.edu.espoch.cafeandino.clases;

import ec.edu.espoch.cafeandino.enumeracion.Talla;

public class ItemPedido {
    // Atributos según UML
    public int identificador;
    public String nombreBebida;
    public Talla talla;
    public String[] extra; 
    public double precio;
    public double descuentoPromocion;
    
    // Constructor según UML
    public ItemPedido(int identificador, String nombreBebida, Talla talla) {
        this.identificador = identificador;
        this.nombreBebida = nombreBebida;
        this.talla = talla;
        extra = new String[3]; // Tamaño fijo de 3, como se infiere del atributo extra:String[]
        this.precio = 0.0;
        this.descuentoPromocion = 0.0;
    }
    
    // Métodos según UML
    
    /**
     * Agrega un extra al primer espacio disponible del arreglo 'extra'.
     * @param nombre El nombre del extra a agregar.
     * @return true si se agregó, false si el arreglo está lleno.
     */
    public boolean agregarExtra(String nombre) {
        for (int i = 0; i < extra.length; i++) {
            if (extra[i] == null) {
                extra[i] = nombre;
                System.out.println("-> Extra '" + nombre + "' añadido al item " + identificador);
                return true;
            }
        }
        System.out.println("-> ERROR: Máximo de extras alcanzado para item " + identificador);
        return false; 
    }

    /**
     * Cambia la talla del producto. La validación de estado del pedido se hace en la clase Pedido.
     * @param nuevaTalla La nueva talla.
     * @return true siempre.
     */
    public boolean cambiarTalla(Talla nuevaTalla) {
        this.talla = nuevaTalla;
        System.out.println("-> Talla de item " + identificador + " cambiada a " + nuevaTalla);
        return true;
    }

    /**
     * Elimina todos los extras (pone todos los elementos del arreglo en null).
     * @return true siempre.
     */
    public boolean eliminarExtra() {
        for (int i = 0; i < extra.length; i++) {
            extra[i] = null;
        }
        System.out.println("-> Todos los extras eliminados del item " + identificador);
        return true;
    }

    /**
     * Aplica el descuento de promoción.
     * @return El valor del descuento aplicado (doble).
     */
    public double aplicarPromocion(Promocion promocion, Cliente cliente) {
        // Implementación simple de la regla de promoción
        if (promocion.nombreBebida.equals(this.nombreBebida) && promocion.talla.equals(this.talla)) {
             this.descuentoPromocion = promocion.descuento;
             System.out.println("-> Promoción aplicada: Item " + identificador + " tiene un descuento de $" + promocion.descuento);
             return promocion.descuento;
        }
        return 0.0;
    }
}
