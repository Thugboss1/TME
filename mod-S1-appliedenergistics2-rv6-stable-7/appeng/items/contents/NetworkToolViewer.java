// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.contents;

import appeng.api.implementations.items.IUpgradeModule;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import appeng.util.Platform;
import appeng.util.inv.filter.IAEItemFilter;
import appeng.api.networking.IGridHost;
import net.minecraft.item.ItemStack;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.util.inv.IAEAppEngInventory;
import appeng.api.implementations.guiobjects.INetworkTool;

public class NetworkToolViewer implements INetworkTool, IAEAppEngInventory
{
    private final AppEngInternalInventory inv;
    private final ItemStack is;
    private final IGridHost gh;
    
    public NetworkToolViewer(final ItemStack is, final IGridHost gHost) {
        this.is = is;
        this.gh = gHost;
        (this.inv = new AppEngInternalInventory(this, 9)).setFilter(new NetworkToolInventoryFilter());
        if (is.func_77942_o()) {
            this.inv.readFromNBT(Platform.openNbtData(is), "inv");
        }
    }
    
    @Override
    public void saveChanges() {
        this.inv.writeToNBT(Platform.openNbtData(this.is), "inv");
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
    }
    
    @Override
    public ItemStack getItemStack() {
        return this.is;
    }
    
    @Override
    public IGridHost getGridHost() {
        return this.gh;
    }
    
    public IItemHandler getInternalInventory() {
        return (IItemHandler)this.inv;
    }
    
    @Override
    public IItemHandler getInventory() {
        return (IItemHandler)this.inv;
    }
    
    private static class NetworkToolInventoryFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return true;
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
            return stack.func_77973_b() instanceof IUpgradeModule && ((IUpgradeModule)stack.func_77973_b()).getType(stack) != null;
        }
    }
}
