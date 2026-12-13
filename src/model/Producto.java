package model;

import java.math.BigDecimal;

// GRASP Experto: conoce precio y stock.
public class Producto {
    public final String id, nombre; public final BigDecimal precio; public int stock;
    public Producto(String id,String nombre,BigDecimal precio,int stock){this.id=id;this.nombre=nombre;this.precio=precio;this.stock=stock;}
    public BigDecimal subtotal(int n){return precio.multiply(BigDecimal.valueOf(n));}
}
