package patterns.strategy;

import java.math.BigDecimal;

// Strategy - interfaz; Factory Method - producto.
public interface Pago { void cobrar(BigDecimal total); }
