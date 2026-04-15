// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import cofh.thermaldynamics.duct.fluid.DuctUnitFluidOmni;
import cofh.thermaldynamics.duct.item.DuctUnitItem;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.block.BlockDuct;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.duct.energy.GridEnergy;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.energy.DuctUnitEnergy;
import cofh.thermaldynamics.duct.DuctItem;
import cofh.redstoneflux.api.IEnergyReceiver;

public class TileDuctOmni extends TileGridStructureBase implements IEnergyReceiver
{
    public TileDuctOmni(final DuctItem ductType) {
        final DuctUnitEnergy energy = new DuctUnitEnergy(this, ductType, 1000, 1000) {
            @Override
            public boolean canConnectToOtherDuct(final DuctUnit<DuctUnitEnergy, GridEnergy, IEnergyReceiver> adjDuct, final byte side, final byte oppositeSide) {
                return super.canConnectToOtherDuct(adjDuct, side, oppositeSide) && (adjDuct.getDuctType() == TDDucts.itemOmni || adjDuct.getDuctType() == TDDucts.itemOmniOpaque);
            }
            
            @Nonnull
            @Override
            protected BlockDuct.ConnectionType getConnectionTypeDuct(final DuctUnitEnergy duct, final int side) {
                return BlockDuct.ConnectionType.CLEAN_DUCT;
            }
        };
        this.addDuctUnits(DuctToken.ENERGY, energy);
        this.addDuctUnits(DuctToken.ITEMS, new DuctUnitItem(this, ductType));
        this.addDuctUnits(DuctToken.FLUID, new DuctUnitFluidOmni(this, ductType));
    }
    
    @Override
    protected DuctToken getPrimaryDuctToken() {
        return DuctToken.ITEMS;
    }
    
    public static class Transparent extends TileDuctOmni
    {
        public Transparent() {
            super(TDDucts.itemOmni);
        }
    }
    
    public static class Opaque extends TileDuctOmni
    {
        public Opaque() {
            super(TDDucts.itemOmniOpaque);
        }
    }
}
