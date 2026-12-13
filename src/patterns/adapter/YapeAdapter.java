package patterns.adapter;

import java.math.BigDecimal;
import patterns.strategy.Pago;

// Adapter - adaptador; Strategy - concreta; Factory Method - producto concreto.
public class YapeAdapter implements Pago {private final ServicioYape servicio=new ServicioYape();public void cobrar(BigDecimal t){servicio.transferir(t.movePointRight(2).longValueExact());}}
