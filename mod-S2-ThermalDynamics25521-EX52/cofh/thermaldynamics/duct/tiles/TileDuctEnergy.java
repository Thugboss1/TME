// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.duct.energy.DuctUnitEnergy;
import cofh.thermaldynamics.duct.Duct;
import cofh.redstoneflux.api.IEnergyReceiver;

public abstract class TileDuctEnergy extends TileGridStructureBase implements IEnergyReceiver
{
    public TileDuctEnergy(final Duct duct) {
        this.addDuctUnits(DuctToken.ENERGY, new DuctUnitEnergy(this, duct));
    }
    
    @Override
    protected DuctToken getPrimaryDuctToken() {
        return DuctToken.ENERGY;
    }
    
    public static class Basic extends TileDuctEnergy
    {
        public Basic() {
            super(TDDucts.energyBasic);
        }
    }
    
    public static class Reinforced extends TileDuctEnergy
    {
        public Reinforced() {
            super(TDDucts.energyReinforced);
        }
    }
    
    public static class Hardened extends TileDuctEnergy
    {
        public Hardened() {
            super(TDDucts.energyHardened);
        }
    }
    
    public static class Signalum extends TileDuctEnergy
    {
        public Signalum() {
            super(TDDucts.energySignalum);
        }
    }
    
    public static class Resonant extends TileDuctEnergy
    {
        public Resonant() {
            super(TDDucts.energyResonant);
        }
    }
}
