package inventory;

import java.nio.file.*;
import java.io.*;
import java.util.*;
import java.math.BigDecimal;
import model.Producto;
import patterns.observer.Observador;

// Singleton - instancia única; Observer - sujeto; GRASP Experto.
public class Inventario {
    private static final Inventario UNICO = new Inventario();
    private static final int MINIMO = 3;
    private static final Path ARCHIVO = Path.of("inventario.txt");
    public final Map<String,Producto> productos = new LinkedHashMap<>();
    private final List<Observador> observadores = new ArrayList<>();
    private Inventario(){}
    public static Inventario instancia(){return UNICO;}
    public void suscribir(Observador o){observadores.add(o);}
    public Producto validar(String id,int n){Producto p=productos.get(id);if(p==null||n<=0||p.stock<n)throw new IllegalArgumentException("Producto o cantidad no disponible");return p;}
    public void descontar(Producto p,int n){p.stock-=n;if(p.stock<=MINIMO)for(Observador o:observadores)o.actualizar(p);}
    public void cargar() throws IOException {
        if(!Files.exists(ARCHIVO)){productos.put("P1",new Producto("P1","Jabón",new BigDecimal("5.50"),20));productos.put("P2",new Producto("P2","Alcohol",new BigDecimal("8.00"),15));guardar();return;}
        for(String l:Files.readAllLines(ARCHIVO)){String[] a=l.split(";");productos.put(a[0],new Producto(a[0],a[1],new BigDecimal(a[2]),Integer.parseInt(a[3])));}
    }
    public void guardar() throws IOException {List<String> ls=new ArrayList<>();for(Producto p:productos.values())ls.add(p.id+";"+p.nombre+";"+p.precio+";"+p.stock);Files.write(ARCHIVO,ls);}
}
