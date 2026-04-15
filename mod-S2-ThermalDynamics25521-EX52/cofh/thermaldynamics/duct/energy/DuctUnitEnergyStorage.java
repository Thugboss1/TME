// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.energy;

import cofh.redstoneflux.api.IEnergyReceiver;
import cofh.thermaldynamics.duct.tiles.DuctUnit;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;

public class DuctUnitEnergyStorage extends DuctUnitEnergy
{
    public DuctUnitEnergyStorage(final TileGrid parent, final Duct duct, final int transferLimit, final int capacity) {
        super(parent, duct, transferLimit, capacity);
    }
    
    @Override
    public boolean canConnectToOtherDuct(final DuctUnit<DuctUnitEnergy, GridEnergy, IEnergyReceiver> adjDuct, final byte side, final byte oppositeSide) {
        return super.canConnectToOtherDuct(adjDuct, side, oppositeSide) && adjDuct.cast() instanceof DuctUnitEnergyStorage;
    }
    
    @Override
    public boolean sendEnergy() {
        return true;
    }
}
