package controller;

import java.io.IOException;
import model.Producto;
import inventory.Inventario;
import patterns.factory.FabricaPago;
import patterns.facade.VentaFacade;

// GRASP Controlador - recibe operaciones de la interfaz.
public class Controlador {
    private final VentaFacade caja;
    private final Inventario inv;

    public Controlador(VentaFacade caja, Inventario inv) {
        this.caja = caja;
        this.inv = inv;
    }

    public void vender(String id, int cantidad, FabricaPago fabrica) throws IOException {
        caja.vender(id, cantidad, fabrica);
    }

    public void listar() {
        System.out.println();
        int anchoCodigo = 6;
        int anchoNombre = 18;
        int anchoPrecio = 12;
        for (Producto producto : inv.productos.values()) {
            anchoCodigo = Math.max(anchoCodigo, producto.id.length());
            anchoNombre = Math.max(anchoNombre, producto.nombre.length());
            anchoPrecio = Math.max(anchoPrecio, 3 + producto.precio.toString().length());
        }

        String fila = "  %-" + anchoCodigo + "s  %-" + anchoNombre + "s  %"
                + anchoPrecio + "s  %5s%n";
        String separador = "  " + "-".repeat(anchoCodigo + anchoNombre + anchoPrecio + 11);
        System.out.printf(fila, "Código", "Producto", "Precio", "Stock");
        System.out.println(separador);
        for (Producto producto : inv.productos.values()) {
            System.out.printf(fila, producto.id, producto.nombre, "S/ " + producto.precio, producto.stock);
        }
        if (inv.productos.isEmpty()) {
            System.out.println("  No hay productos en el inventario.");
        }
        System.out.println(separador);
    }
}
