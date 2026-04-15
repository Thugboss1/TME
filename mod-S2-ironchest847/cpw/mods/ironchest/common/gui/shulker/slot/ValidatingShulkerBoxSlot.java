// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.gui.shulker.slot;

import net.minecraft.block.BlockShulkerBox;
import net.minecraft.block.Block;
import cpw.mods.ironchest.common.blocks.shulker.BlockIronShulkerBox;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class ValidatingShulkerBoxSlot extends Slot
{
    public ValidatingShulkerBoxSlot(final IInventory inventoryIn, final int slotIndex, final int xPosition, final int yPosition) {
        super(inventoryIn, slotIndex, xPosition, yPosition);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return !(Block.func_149634_a(stack.func_77973_b()) instanceof BlockIronShulkerBox) && !(Block.func_149634_a(stack.func_77973_b()) instanceof BlockShulkerBox);
    }
}
