// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import cofh.thermaldynamics.duct.energy.DuctUnitEnergy;
import cofh.thermaldynamics.duct.energy.GridEnergy;
import cofh.redstoneflux.api.IEnergyReceiver;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.duct.item.DuctUnitItem;
import cofh.thermaldynamics.duct.Duct;

public abstract class TileDuctItem extends TileGridStructureBase
{
    public TileDuctItem(final Duct duct) {
        this.addDuctUnits(DuctToken.ITEMS, new DuctUnitItem(this, duct));
    }
    
    @Override
    protected DuctToken getPrimaryDuctToken() {
        return DuctToken.ITEMS;
    }
    
    public static class Basic extends TileDuctItem
    {
        public Basic(final Duct duct) {
            super(duct);
        }
        
        public static class Transparent extends Basic
        {
            public Transparent() {
                super(TDDucts.itemBasic);
            }
        }
        
        public static class Opaque extends Basic
        {
            public Opaque() {
                super(TDDucts.itemBasicOpaque);
            }
        }
    }
    
    public static class Fast extends TileDuctItem
    {
        public Fast(final Duct duct) {
            super(duct);
        }
        
        public static class Transparent extends Fast
        {
            public Transparent() {
                super(TDDucts.itemFast);
            }
        }
        
        public static class Opaque extends Fast
        {
            public Opaque() {
                super(TDDucts.itemFastOpaque);
            }
        }
    }
    
    public static class Energy extends TileDuctItem implements IEnergyReceiver
    {
        public Energy(final Duct duct) {
            super(duct);
            this.addDuctUnits(DuctToken.ENERGY, new DuctUnitEnergy(this, duct, GridEnergy.XFER[1], GridEnergy.XFER[1] * 5));
        }
        
        public static class Transparent extends Energy
        {
            public Transparent() {
                super(TDDucts.itemEnergy);
            }
        }
        
        public static class Opaque extends Energy
        {
            public Opaque() {
                super(TDDucts.itemEnergyOpaque);
            }
        }
    }
    
    public static class EnergyFast extends TileDuctItem implements IEnergyReceiver
    {
        public EnergyFast(final Duct duct) {
            super(duct);
            this.addDuctUnits(DuctToken.ENERGY, new DuctUnitEnergy(this, duct, GridEnergy.XFER[1], GridEnergy.XFER[1] * 5));
        }
        
        public static class Transparent extends EnergyFast
        {
            public Transparent() {
                super(TDDucts.itemEnergyFast);
            }
        }
        
        public static class Opaque extends EnergyFast
        {
            public Opaque() {
                super(TDDucts.itemEnergyFastOpaque);
            }
        }
    }
}
