package ec.edu.espoch.cafeandino; //UNA CARPETA, ORGANIZA ARCHIVOS
/*
    SINTAXIS: Ctrl + Espacio + Enter
 */
import ec.edu.espoch.cafeandino.clases.Cliente;
import ec.edu.espoch.cafeandino.clases.Factura;
import ec.edu.espoch.cafeandino.clases.ItemPedido;
import ec.edu.espoch.cafeandino.clases.Pedido;
import ec.edu.espoch.cafeandino.clases.Promocion;

import ec.edu.espoch.cafeandino.enumeracion.EstadoPedido;
import ec.edu.espoch.cafeandino.enumeracion.Talla;
import ec.edu.espoch.cafeandino.enumeracion.TipoDePago;

import java.time.LocalDateTime;

public class CafeAndino {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("  CAFÉ ANDINO - SIMULACIÓN DE MAÑANA DE LANZAMIENTO");
        System.out.println("==================================================");
        
        // Precios base para simular el cálculo de total
        double PRECIO_LATTE = 3.50;
        double PRECIO_ESPRESSO = 2.00;
        double PRECIO_CHOCOLATE = 4.00;
        double PRECIO_GALLETA = 1.50;
        double PRECIO_CAPUCHINO = 3.00;
        
        // ================================================================
        // ESCENA 1 (07:02): Pedido de Ana (Transacción Exitosa y Promoción)
        // ================================================================
        System.out.println("--- [ESCENA 1: ANA (07:02)] ---");
        
        // CREACIÓN DEL PEDIDO (MATEO - Cajero)
        Pedido pedidoAna = new Pedido(1001);
        Cliente clienteAna = new Cliente(1, "Ana", "", "1000000000001"); 
        
        // CREACIÓN Y ASIGNACIÓN DE ITEMS
        ItemPedido itemLatte = new ItemPedido(1, "Latte", Talla.MEDIANO);
        itemLatte.precio = PRECIO_LATTE;
        
        ItemPedido itemEspresso = new ItemPedido(2, "Espresso", Talla.PEQUEÑO);
        itemEspresso.precio = PRECIO_ESPRESSO;
        
        // EXTRAS
        itemLatte.agregarExtra("Avena");
        itemLatte.agregarExtra("Jarabe Vainilla");
        
        // AGREGAR ITEMS AL PEDIDO
        pedidoAna.agregarltems(itemLatte);
        pedidoAna.agregarltems(itemEspresso);
        
        // APLICAR PROMOCIÓN (Regla: Latte Mediano)
        Promocion promoDia = new Promocion(1, "Latte Mediano Promo", "Latte", Talla.MEDIANO, true, 0.50, LocalDateTime.now().toString());
        itemLatte.aplicarPromocion(promoDia, clienteAna); 
        
        pedidoAna.calcularTotal(); // Recalcula total con el descuento del ítem
        
        // FLUJO DE ESTADOS (VALENTINA/MARCOS - Barista/Mesero)
        pedidoAna.cambiarEstado(EstadoPedido.PREPARADO); // Estado según UML
        pedidoAna.cambiarEstado(EstadoPedido.LISTO);
        
        // Facturación antes de la entrega
        Factura facturaAna = new Factura(1, TipoDePago.TARJETA);
        facturaAna.generarFactura(pedidoAna, clienteAna); 
        
        pedidoAna.cambiarEstado(EstadoPedido.ENTREGADO); // Marcos marca como entregado
        
        
        // ================================================================
        // ESCENA 2 (07:30): Pedido de Andrés (Transacción Cancelada por error y Reglas de validación)
        // ================================================================
        System.out.println("--- [ESCENA 2: ANDRÉS (07:30)] ---");

        Pedido pedidoAndres = new Pedido(1002);
        
        ItemPedido itemChocolate = new ItemPedido(3, "Chocolate Caliente", Talla.GRANDE);
        itemChocolate.precio = PRECIO_CHOCOLATE;
        
        ItemPedido itemGalletaUno = new ItemPedido(4, "Galleta de Avena", Talla.PEQUEÑO);
        itemGalletaUno.precio = PRECIO_GALLETA;
        
        pedidoAndres.agregarltems(itemChocolate);
        pedidoAndres.agregarltems(itemGalletaUno);
        
        // Simulación: Cliente pide cambiar la talla cuando ya está en CREADO (Debería funcionar)
        itemChocolate.cambiarTalla(Talla.MEDIANO);
        
        // Cliente cambia de idea antes de que se prepare. Mateo lo marca como Preparado por error:
        pedidoAndres.cambiarEstado(EstadoPedido.PREPARADO);
        
        // Simulación: Intento de agregar ítem en estado PREPARADO (Debe fallar)
        ItemPedido itemExtraFallido = new ItemPedido(5, "Tostada", Talla.PEQUEÑO);
        pedidoAndres.agregarltems(itemExtraFallido); 
        
        // CANCELAR PEDIDO (Con motivo obligatorio)
        pedidoAndres.cancelarPedido("Cliente cambió de idea después de que empezó la preparación.");
        
        // Simulación: Intento de cambiar el estado de un pedido CANCELADO (Debe fallar)
        pedidoAndres.cambiarEstado(EstadoPedido.LISTO);
        
        
        // ================================================================
        // ESCENA 3 (08:05): Pedido de Diana (Factura, Observaciones y Descuento General)
        // ================================================================
        System.out.println("--- [ESCENA 3: DIANA (08:05)] ---");
        
        Pedido pedidoDiana = new Pedido(1003);
        Cliente clienteDiana = new Cliente(2, "Diana", "Calle Sol", "1710203040001"); // Cliente con RUC
        
        ItemPedido itemCafeAlergia = new ItemPedido(6, "Café con Jarabe", Talla.GRANDE);
        itemCafeAlergia.precio = 5.00; 
        
        pedidoDiana.agregarltems(itemCafeAlergia);
        
        // Aplica un descuento general (e.g., por tener RUC de empresa)
        pedidoDiana.calcularDescuento(10.0); // 10% de descuento general

        // AÑADIR OBSERVACIÓN DE ALERGIA (Valentina)
        pedidoDiana.agregarObservacion("sin trazas de nueces. Cambio de jarra y limpieza extra.");
        
        // FLUJO DE ESTADOS
        pedidoDiana.cambiarEstado(EstadoPedido.PREPARADO);
        pedidoDiana.cambiarEstado(EstadoPedido.LISTO);
        
        // ENTREGA Y FACTURACIÓN (Marcos)
        Factura facturaDiana = new Factura(2, TipoDePago.EFECTIVO);
        facturaDiana.generarFactura(pedidoDiana, clienteDiana); // Genera la factura con RUC
        
        pedidoDiana.cambiarEstado(EstadoPedido.ENTREGADO);

        
        // ================================================================
        // ESCENA 4 (09:00): Turista Francés (Fidelidad)
        // ================================================================
        System.out.println("--- [ESCENA 4: TURISTA (09:00)] ---");
        
        Pedido pedidoTurista = new Pedido(1004);
        Cliente clienteTurista = new Cliente(3, "Pierre", "París", ""); // Cliente sin RUC
        
        ItemPedido itemCapuchino = new ItemPedido(7, "Capuchino", Talla.MEDIANO);
        itemCapuchino.precio = PRECIO_CAPUCHINO;
        
        pedidoTurista.agregarltems(itemCapuchino);
        
        // ENTREGA y PAGO con TARJETA
        pedidoTurista.cambiarEstado(EstadoPedido.PREPARADO);
        pedidoTurista.cambiarEstado(EstadoPedido.LISTO);
        
        Factura facturaTurista = new Factura(3, TipoDePago.TARJETA); 
        facturaTurista.generarFactura(pedidoTurista, clienteTurista); // Genera recibo sin RUC
        
        pedidoTurista.cambiarEstado(EstadoPedido.ENTREGADO);
        
        // Programa de fidelidad: se le agregan 15 puntos.
        clienteTurista.agregarPuntos(15);
        
    }
}
