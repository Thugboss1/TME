// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import net.minecraft.item.ItemStack;
import appeng.api.networking.security.IActionSource;
import net.minecraftforge.items.IItemHandler;
import appeng.api.networking.IGridNode;

public interface IContainerCraftingPacket
{
    IGridNode getNetworkNode();
    
    IItemHandler getInventoryByName(final String p0);
    
    IActionSource getActionSource();
    
    boolean useRealItems();
    
    ItemStack[] getViewCells();
}
