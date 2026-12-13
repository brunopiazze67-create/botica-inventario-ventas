package patterns.strategy;

import java.math.BigDecimal;

// Strategy - concreta; Factory Method - producto concreto.
public class Efectivo implements Pago {public void cobrar(BigDecimal t){System.out.println("Strategy: efectivo S/ "+t);}}
