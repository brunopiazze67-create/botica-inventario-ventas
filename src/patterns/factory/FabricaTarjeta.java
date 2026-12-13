package patterns.factory;

import patterns.strategy.Pago;
import patterns.strategy.Tarjeta;

// Factory Method - creador concreto.
public class FabricaTarjeta extends FabricaPago {public Pago crear(){return new Tarjeta();}}
