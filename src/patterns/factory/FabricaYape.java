package patterns.factory;

import patterns.strategy.Pago;
import patterns.adapter.YapeAdapter;

// Factory Method - creador concreto.
public class FabricaYape extends FabricaPago {public Pago crear(){return new YapeAdapter();}}
