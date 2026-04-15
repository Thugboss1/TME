// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.appeng.networking;

import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCraftingPatternChange;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.api.networking.IGrid;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import appeng.api.config.PowerUnits;
import appeng.api.networking.energy.IEnergyGrid;
import thelm.packagedauto.tile.TileUnpackager;

public class HostHelperTileUnpackager extends HostHelperTile<TileUnpackager>
{
    public HostHelperTileUnpackager(final TileUnpackager tile) {
        super(tile);
    }
    
    public void chargeEnergy() {
        if (this.isActive()) {
            final IGrid grid = this.getNode().getGrid();
            final IEnergyGrid energyGrid = (IEnergyGrid)grid.getCache((Class)IEnergyGrid.class);
            final double conversion = PowerUnits.RF.convertTo(PowerUnits.AE, 1.0);
            final int request = Math.min(this.tile.getEnergyStorage().getMaxReceive(), this.tile.getEnergyStorage().getMaxEnergyStored() - this.tile.getEnergyStorage().getEnergyStored());
            final double available = energyGrid.extractAEPower((request + 0.5) * conversion, Actionable.SIMULATE, PowerMultiplier.CONFIG);
            final int extract = (int)(available / conversion);
            energyGrid.extractAEPower(extract * conversion, Actionable.MODULATE, PowerMultiplier.CONFIG);
            this.tile.getEnergyStorage().receiveEnergy(extract, false);
        }
    }
    
    public void postPatternChange() {
        if (this.isActive()) {
            final IGrid grid = this.getNode().getGrid();
            grid.postEvent((MENetworkEvent)new MENetworkCraftingPatternChange((ICraftingProvider)this.tile, this.getNode()));
        }
    }
}
