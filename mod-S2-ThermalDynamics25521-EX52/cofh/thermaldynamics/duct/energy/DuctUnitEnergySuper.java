// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.energy;

import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;

public class DuctUnitEnergySuper extends DuctUnitEnergy
{
    public DuctUnitEnergySuper(final TileGrid parent, final Duct duct, final int transferLimit, final int capacity) {
        super(parent, duct, transferLimit, capacity);
    }
    
    @Override
    public GridEnergySuper createGrid() {
        return new GridEnergySuper(this.parent.world(), this.getTransferLimit(), this.getCapacity());
    }
}
