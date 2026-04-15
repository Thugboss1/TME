// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.SlotCrafting;

public class SlotCraftingLocked extends SlotCrafting
{
    public SlotCraftingLocked(final EntityPlayer player, final InventoryCrafting craftMatrix, final IInventory inventory, final int index, final int x, final int y) {
        super(player, craftMatrix, inventory, index, x, y);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        return false;
    }
}
