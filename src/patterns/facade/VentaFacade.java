package patterns.facade;

import java.nio.file.*;
import java.io.*;
import model.Producto;
import model.Venta;
import inventory.Inventario;
import patterns.strategy.Pago;
import patterns.factory.FabricaPago;

// Facade - fachada; GRASP Creador; Strategy - contexto.
public class VentaFacade {
    private final Inventario inv;
    public VentaFacade(Inventario i){inv=i;}
    public void vender(String id,int n,FabricaPago f) throws IOException {
        Producto p=inv.validar(id,n); Venta v=new Venta(p,n); Pago pago=f.crear();
        System.out.println("Factory Method: "+pago.getClass().getSimpleName());
        pago.cobrar(v.total()); inv.descontar(p,n); inv.guardar();
        Files.writeString(Path.of("ventas.txt"),id+";"+n+";"+v.total()+";"+pago.getClass().getSimpleName()+System.lineSeparator(),StandardOpenOption.CREATE,StandardOpenOption.APPEND);
        System.out.println("Facade: venta registrada S/ "+v.total());
    }
}
