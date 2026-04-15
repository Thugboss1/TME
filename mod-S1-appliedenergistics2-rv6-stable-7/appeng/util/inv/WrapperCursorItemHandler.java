// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.items.ItemStackHandler;

public class WrapperCursorItemHandler extends ItemStackHandler
{
    private final InventoryPlayer inv;
    
    public WrapperCursorItemHandler(final InventoryPlayer inventoryPlayer) {
        super(1);
        this.inv = inventoryPlayer;
        this.setStackInSlot(0, inventoryPlayer.func_70445_o());
    }
    
    protected void onContentsChanged(final int slot) {
        this.inv.func_70437_b(this.getStackInSlot(slot));
    }
}
