package patterns.factory;

import patterns.strategy.Pago;
import patterns.strategy.Efectivo;

// Factory Method - creador concreto.
public class FabricaEfectivo extends FabricaPago {public Pago crear(){return new Efectivo();}}
