package patterns.observer;

import model.Producto;

// Observer - observador concreto.
public class AlertaConsola implements Observador { public void actualizar(Producto p){System.out.println("Observer: stock bajo de "+p.nombre+" ("+p.stock+")");} }
