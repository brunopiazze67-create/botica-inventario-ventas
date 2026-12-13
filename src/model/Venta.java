package model;

import java.math.BigDecimal;

// GRASP Experto: calcula total de la venta.
public class Venta {final Producto producto;final int cantidad;public Venta(Producto p,int n){producto=p;cantidad=n;}public BigDecimal total(){return producto.subtotal(cantidad);}}
