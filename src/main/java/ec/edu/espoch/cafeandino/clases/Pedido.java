package ec.edu.espoch.cafeandino.clases;

import ec.edu.espoch.cafeandino.enumeracion.EstadoPedido;

import java.time.LocalDateTime;

public class Pedido {
    // Atributos según UML
    public int identificador;
    public EstadoPedido estadoPedido;
    public double descuento;
    public String motivoCancelado;
    public double total;
    public String fecha;
    public ItemPedido[] items;
    public String observacion; // Añadido para la historia
    
    // Constructor. Ajustado para recibir ID y no Estado, asumiendo que siempre inicia CREADO
    public Pedido(int identificador) {
        this.identificador = identificador;
        this.estadoPedido = EstadoPedido.CREADO; // Todo pedido inicia CREADO
        this.descuento = 0.0;
        this.total = 0.0;
        this.fecha = LocalDateTime.now().toString();
        this.items = new ItemPedido[10]; // Asume un máximo de 10 ítems
        this.observacion = "";
        System.out.println("\n[Pedido " + identificador + "] Creado. Estado: " + estadoPedido);
    }
    
    // Métodos según UML
    
    /**
     * Agrega un ítem al primer espacio disponible en el arreglo de items.
     * @return true si se agregó, false si el arreglo está lleno.
     */
    public boolean agregarltems(ItemPedido item) {
        // Verificar si el pedido ya está en preparación (regla de la historia)
        if (this.estadoPedido != EstadoPedido.CREADO) {
            System.err.println("-> ERROR: No se puede agregar ítems al pedido " + identificador + " en estado " + estadoPedido);
            return false;
        }
        
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                items[i] = item;
                System.out.println("-> Item #" + item.identificador + " añadido al Pedido " + identificador);
                this.calcularTotal(); // Recalcula el total al agregar
                return true;
            }
        }
        System.err.println("-> ERROR: Máximo de ítems por pedido alcanzado.");
        return false;
    }
    
    /**
     * Elimina un ítem. (Implementación simple buscando por ID)
     * @return true si se eliminó, false si no se encontró o no se puede modificar el pedido.
     */
    public boolean eliminarltems(ItemPedido item) {
        // Verificar si el pedido ya está en preparación (regla de la historia)
        if (this.estadoPedido != EstadoPedido.CREADO) {
            System.err.println("-> ERROR: No se puede eliminar ítems del pedido " + identificador + " en estado " + estadoPedido);
            return false;
        }
        
        for (int i = 0; i < items.length; i++) {
            // Se asume que la igualdad se da por el objeto ItemPedido, pero se usa ID para simplicidad
            if (items[i] != null && items[i].identificador == item.identificador) {
                items[i] = null; // Elimina el ítem
                this.calcularTotal(); // Recalcula el total al eliminar
                System.out.println("-> Item #" + item.identificador + " eliminado del Pedido " + identificador);
                return true;
            }
        }
        System.err.println("-> ERROR: Item #" + item.identificador + " no encontrado en el pedido.");
        return false;
    }
    
    /**
     * Cambia el estado del pedido, aplicando las reglas del UML y la historia.
     * @return true si el cambio fue exitoso, false si fue denegado.
     */
    public boolean cambiarEstado(EstadoPedido nuevoEstado) {
        EstadoPedido actual = this.estadoPedido;
        
        // Regla: No se puede marcar Entregado si el pedido no pasó por Listo
        if (nuevoEstado == EstadoPedido.ENTREGADO && actual != EstadoPedido.LISTO) {
            System.err.println("-> ERROR: No se puede ENTREGAR el pedido " + identificador + " si no está LISTO. Estado actual: " + actual);
            return false;
        }
        
        // Evita cambiar el estado si ya está cerrado (Entregado o Cancelado)
        if (actual == EstadoPedido.ENTREGADO || actual == EstadoPedido.CANCELADO) {
            System.err.println("-> ERROR: El pedido " + identificador + " ya está cerrado (" + actual + ").");
            return false;
        }

        this.estadoPedido = nuevoEstado;
        System.out.println("-> Estado del Pedido " + identificador + " cambiado a: **" + nuevoEstado + "**");
        return true;
    }
    
    /**
     * Cancela el pedido, aplicando la regla de la historia (solo desde Creado o Preparado)
     * y la obligación de incluir motivo.
     * @return true si se canceló, false si falló la validación.
     */
    public boolean cancelarPedido(String motivo) {
        // Regla: Cancelado puede ocurrir solo desde Creado o Preparado (UML y Notas de Sofía).
        if (this.estadoPedido == EstadoPedido.CREADO || this.estadoPedido == EstadoPedido.PREPARADO) {
            if (motivo == null || motivo.trim().isEmpty()) {
                System.err.println("-> ERROR: Para CANCELAR, siempre registrar motivo.");
                return false;
            }
            this.estadoPedido = EstadoPedido.CANCELADO;
            this.motivoCancelado = motivo;
            System.out.println("-> Pedido " + identificador + " CANCELADO. Motivo: " + motivo);
            return true;
        }
        
        System.err.println("-> ERROR: No se puede cancelar el pedido " + identificador + ". Ya está en estado: " + this.estadoPedido);
        return false;
    }
    
    /**
     * Agrega una observación al pedido.
     */
    public boolean agregarObservacion(String obs) {
        this.observacion = obs;
        System.out.println("-> Observación añadida: " + obs);
        return true;
    }
    
    /**
     * Calcula el total sumando los precios de los ítems y aplicando descuentos.
     * (Implementación simple: asume precios base en ItemPedido, sin lógica de cálculo de impuestos)
     * @return El total calculado (doble).
     */
    public double calcularTotal() {
        this.total = 0.0;
        for (ItemPedido item : items) {
            if (item != null) {
                // Suma (precio base - descuento de promoción)
                this.total += (item.precio - item.descuentoPromocion);
            }
        }
        // Aplica el descuento general del pedido
        this.total = this.total * (1 - this.descuento / 100.0);
        System.out.println("-> Total del Pedido " + identificador + " recalculado: $" + String.format("%.2f", this.total));
        return this.total;
    }
    
    /**
     * Calcula y aplica un descuento general al pedido.
     * @param porcentaje El porcentaje de descuento a aplicar.
     * @return El descuento aplicado (doble).
     */
    public double calcularDescuento(double porcentaje) {
        double descuentoAplicado = this.total * (porcentaje / 100.0);
        this.descuento = porcentaje;
        this.calcularTotal(); // Recalcula el total con el nuevo descuento
        System.out.println("-> Descuento general del Pedido " + identificador + " aplicado: " + porcentaje + "%");
        return descuentoAplicado;
    }
}
