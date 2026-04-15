// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.inventory;

import slimeknights.tconstruct.library.tools.Pattern;
import slimeknights.tconstruct.library.tools.IPattern;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotStencil extends Slot
{
    private boolean requireBlank;
    
    public SlotStencil(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition, final boolean requireBlank) {
        super(inventoryIn, index, xPosition, yPosition);
        this.requireBlank = requireBlank;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return stack != null && stack.func_77973_b() instanceof IPattern && (!this.requireBlank || !(stack.func_77973_b() instanceof Pattern) || ((Pattern)stack.func_77973_b()).isBlankPattern(stack));
    }
}
