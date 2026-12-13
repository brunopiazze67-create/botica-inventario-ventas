package app;

import java.io.IOException;
import java.util.Scanner;
import java.math.BigDecimal;
import model.Producto;
import inventory.Inventario;
import patterns.observer.AlertaConsola;
import patterns.factory.FabricaPago;
import patterns.factory.FabricaEfectivo;
import patterns.factory.FabricaTarjeta;
import patterns.factory.FabricaYape;
import patterns.facade.VentaFacade;
import controller.Controlador;

public class Main {
    public static void main(String[] args) throws IOException {
        Inventario inv = Inventario.instancia();
        inv.cargar();
        inv.suscribir(new AlertaConsola());
        VentaFacade caja = new VentaFacade(inv);
        Controlador control = new Controlador(caja, inv);
        if (args.length > 0 && args[0].equals("demo")) {
            System.out.println("Singleton: " + (inv == Inventario.instancia()));
            inv.productos.clear(); inv.productos.put("P1", new Producto("P1", "Jabón", new BigDecimal("5.50"), 6));
            control.vender("P1", 1, new FabricaEfectivo());
            control.vender("P1", 1, new FabricaTarjeta());
            control.vender("P1", 2, new FabricaYape());
            try { control.vender("P1", 99, new FabricaYape()); } catch (IllegalArgumentException e) { System.out.println("Rechazo esperado: " + e.getMessage()); }
            control.listar(); return;
        }
        mostrarMenu(control);
    }

    private static void mostrarMenu(Controlador control) throws IOException {
        Scanner entrada = new Scanner(System.in);
        while (true) {
            System.out.println("""

                ================================================
                  BOTICA | Inventario y ventas
                ================================================
                  [1] Consultar inventario
                  [2] Registrar venta
                  [3] Salir
                ------------------------------------------------""");
            System.out.print("  Elige una opción: ");
            if (!entrada.hasNextLine()) {
                return;
            }
            try {
                switch (entrada.nextLine().strip()) {
                    case "1" -> consultarInventario(entrada, control);
                    case "2" -> registrarVenta(entrada, control);
                    case "3" -> {
                        System.out.println("\n  Sesión finalizada.");
                        return;
                    }
                    default -> System.out.println("\n  Elige 1, 2 o 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\n  Ingresa un número entero para la cantidad.");
            } catch (IllegalArgumentException e) {
                System.out.println("\n  " + e.getMessage());
            }
        }
    }

    private static void consultarInventario(Scanner entrada, Controlador control) {
        System.out.println("\n  INVENTARIO");
        control.listar();
        System.out.println("\n  [0] Volver al menú");
        while (true) {
            System.out.print("  Escribe 0 y pulsa Enter: ");
            if (!entrada.hasNextLine() || entrada.nextLine().strip().equals("0")) {
                return;
            }
            System.out.println("  Pulsa 0 para regresar al menú principal.");
        }
    }

    private static void registrarVenta(Scanner entrada, Controlador control) throws IOException {
        System.out.println("\n  REGISTRAR VENTA");
        control.listar();
        System.out.print("\n  Código del producto: ");
        String id = entrada.nextLine().strip();
        System.out.print("  Cantidad: ");
        int cantidad = Integer.parseInt(entrada.nextLine().strip());

        System.out.println("""

                  MEDIO DE PAGO
                  [1] Efectivo   [2] Tarjeta   [3] Yape""");
        System.out.print("  Elige un medio de pago: ");
        FabricaPago fabrica = switch (entrada.nextLine().strip()) {
            case "1" -> new FabricaEfectivo();
            case "2" -> new FabricaTarjeta();
            case "3" -> new FabricaYape();
            default -> throw new IllegalArgumentException("Elige 1, 2 o 3 para el medio de pago.");
        };
        System.out.println("\n  RESUMEN DE LA OPERACIÓN");
        System.out.println("  ------------------------------------------------");
        control.vender(id, cantidad, fabrica);
    }
}
