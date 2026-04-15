// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.duct.energy.DuctUnitEnergyEnder;
import cofh.thermaldynamics.duct.fluid.DuctUnitFluidEnder;
import cofh.thermaldynamics.duct.item.DuctUnitItemEnder;
import cofh.thermaldynamics.duct.Duct;

public class TileDuctEnder extends TileGridStructureBase
{
    public static final int NODE_TRANSFER = 4000;
    
    public TileDuctEnder(final Duct duct) {
        this.addDuctUnits(DuctToken.ITEMS, new DuctUnitItemEnder(this, duct));
        this.addDuctUnits(DuctToken.FLUID, new DuctUnitFluidEnder(this, duct));
        this.addDuctUnits(DuctToken.ENERGY, new DuctUnitEnergyEnder(this, duct, 4000, 20000));
    }
    
    @Override
    protected DuctToken getPrimaryDuctToken() {
        return DuctToken.ITEMS;
    }
    
    public static class Transparent extends TileDuctEnder
    {
        public Transparent() {
            super(TDDucts.ender);
        }
    }
    
    public static class Opaque extends TileDuctEnder
    {
        public Opaque() {
            super(TDDucts.enderOpaque);
        }
    }
}
