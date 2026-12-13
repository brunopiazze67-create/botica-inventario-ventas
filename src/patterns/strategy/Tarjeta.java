package patterns.strategy;

import java.math.BigDecimal;

// Strategy - concreta; Factory Method - producto concreto.
public class Tarjeta implements Pago {public void cobrar(BigDecimal t){System.out.println("Strategy: tarjeta simulada S/ "+t);}}
