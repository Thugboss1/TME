// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.guiobjects;

import net.minecraftforge.items.IItemHandler;
import appeng.api.networking.IGridHost;

public interface INetworkTool extends IGuiItemObject
{
    IGridHost getGridHost();
    
    IItemHandler getInventory();
}
