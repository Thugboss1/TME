// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.integration.appeng.networking;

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
import thelm.packagedauto.tile.TileBase;
import thelm.packageddraconic.tile.TileMarkedInjector;
import thelm.packagedauto.integration.appeng.networking.HostHelperTile;

public class HostHelperTileMarkedInjector extends HostHelperTile<TileMarkedInjector>
{
    public HostHelperTileMarkedInjector(final TileMarkedInjector tile) {
        super((TileBase)tile);
        this.gridBlock.flags.remove(GridFlags.REQUIRE_CHANNEL);
    }
    
    public void ejectItem() {
        if (this.isActive()) {
            final IGrid grid = this.getNode().getGrid();
            final IStorageGrid storageGrid = (IStorageGrid)grid.getCache((Class)IStorageGrid.class);
            final IEnergyGrid energyGrid = (IEnergyGrid)grid.getCache((Class)IEnergyGrid.class);
            final IItemStorageChannel storageChannel = (IItemStorageChannel)AEApi.instance().storage().getStorageChannel((Class)IItemStorageChannel.class);
            final IMEMonitor<IAEItemStack> inventory = (IMEMonitor<IAEItemStack>)storageGrid.getInventory((IStorageChannel)storageChannel);
            final ItemStack is = ((TileMarkedInjector)this.tile).getInventory().func_70301_a(0);
            if (!is.func_190926_b()) {
                final IAEItemStack stack = (IAEItemStack)storageChannel.createStack((Object)is);
                final IAEItemStack rem = (IAEItemStack)AEApi.instance().storage().poweredInsert((IEnergySource)energyGrid, (IMEInventory)inventory, (IAEStack)stack, (IActionSource)this.source, Actionable.MODULATE);
                if (rem == null || rem.getStackSize() == 0L) {
                    ((TileMarkedInjector)this.tile).getInventory().func_70299_a(0, ItemStack.field_190927_a);
                }
                else if (rem.getStackSize() < stack.getStackSize()) {
                    ((TileMarkedInjector)this.tile).getInventory().func_70299_a(0, rem.createItemStack());
                }
            }
        }
    }
}
