package ec.edu.espoch.cafeandino.clases;

import ec.edu.espoch.cafeandino.enumeracion.EstadoPedido;
import ec.edu.espoch.cafeandino.enumeracion.TipoDePago;

public class Factura {
    // Atributos según UML
    public int id;
    public TipoDePago tipoDePago;
    public double monto;
    public String RUC;
    public int idPedido;
    
    // Constructor según UML
    public Factura(int id, TipoDePago tipoDePago) {
        this.id = id;
        this.tipoDePago = tipoDePago;
    }
    
    // Métodos según UML
    /**
     * Genera la factura, obteniendo RUC y monto del cliente y pedido.
     * @return true si se generó, false si falta RUC (para facturación formal).
     */
    public boolean generarFactura(Pedido pedido, Cliente cliente) {
        // La factura se genera si el pedido está LISTO (o entregado, pero se hace antes de entregar)
        if (pedido.estadoPedido != EstadoPedido.LISTO && pedido.estadoPedido != EstadoPedido.ENTREGADO) {
            System.err.println("-> ERROR: La Factura no se puede generar si el pedido " + pedido.identificador + " no está Listo.");
            return false;
        }

        // Si el cliente tiene RUC, se registra como factura (si no, como recibo/venta final)
        if (cliente.RUC != null && !cliente.RUC.trim().isEmpty()) {
            this.RUC = cliente.RUC;
        } else {
            this.RUC = "Consumidor Final"; // O se deja vacío si es un recibo simple
        }
        
        // Asigna el monto final del pedido
        this.monto = pedido.total;
        this.idPedido = pedido.identificador;
        
        System.out.println("-> [Factura " + id + "] GENERADA. Tipo: " + this.tipoDePago);
        System.out.println("   RUC: " + RUC + ", Monto: $" + String.format("%.2f", monto) + ", ID Pedido: " + idPedido);
        
        // Se considera exitosa si se completa el proceso
        return true;
    }
}
