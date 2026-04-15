// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.appeng.networking;

import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCraftingPatternChange;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.PowerUnits;
import appeng.api.storage.IMEMonitor;
import appeng.api.networking.IGrid;
import net.minecraft.item.ItemStack;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IMEInventory;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.config.Actionable;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.storage.IStorageGrid;
import appeng.api.networking.GridFlags;
import thelm.packagedauto.tile.TilePackagerExtension;

public class HostHelperTilePackagerExtension extends HostHelperTile<TilePackagerExtension>
{
    public HostHelperTilePackagerExtension(final TilePackagerExtension tile) {
        super(tile);
        this.gridBlock.flags.remove(GridFlags.REQUIRE_CHANNEL);
    }
    
    public void ejectItem() {
        if (this.isActive()) {
            final IGrid grid = this.getNode().getGrid();
            final IStorageGrid storageGrid = (IStorageGrid)grid.getCache((Class)IStorageGrid.class);
            final IEnergyGrid energyGrid = (IEnergyGrid)grid.getCache((Class)IEnergyGrid.class);
            final IItemStorageChannel storageChannel = (IItemStorageChannel)AEApi.instance().storage().getStorageChannel((Class)IItemStorageChannel.class);
            final IMEMonitor<IAEItemStack> inventory = (IMEMonitor<IAEItemStack>)storageGrid.getInventory((IStorageChannel)storageChannel);
            final IAEItemStack stack = (IAEItemStack)storageChannel.createStack((Object)this.tile.getInventory().func_70301_a(9));
            final IAEItemStack rem = (IAEItemStack)AEApi.instance().storage().poweredInsert((IEnergySource)energyGrid, (IMEInventory)inventory, (IAEStack)stack, (IActionSource)this.source, Actionable.MODULATE);
            if (rem == null || rem.getStackSize() == 0L) {
                this.tile.getInventory().func_70299_a(9, ItemStack.field_190927_a);
            }
            else if (rem.getStackSize() < stack.getStackSize()) {
                this.tile.getInventory().func_70299_a(9, rem.createItemStack());
            }
        }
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
