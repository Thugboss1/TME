// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.container;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;

public class ContainerFriendsList extends ContainerCore
{
    public ContainerFriendsList(final InventoryPlayer inventory) {
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return true;
    }
    
    public boolean supportsShiftClick(final int slotIndex) {
        return false;
    }
    
    @Override
    protected int getPlayerInventoryVerticalOffset() {
        return 0;
    }
    
    @Override
    protected int getSizeInventory() {
        return 0;
    }
}
