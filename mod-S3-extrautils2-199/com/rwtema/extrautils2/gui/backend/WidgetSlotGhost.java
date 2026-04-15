// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;

public class WidgetSlotGhost extends WidgetSlotItemHandler implements ISlotClick
{
    public WidgetSlotGhost(final IItemHandlerModifiable itemHandlerModifiable, final int index, final int xPosition, final int yPosition) {
        super((IItemHandler)itemHandlerModifiable, index, xPosition, yPosition);
    }
    
    @Override
    public ItemStack slotClick(final DynamicContainer dynamicContainer, final int slotId, final int clickedButton, final ClickType mode, final EntityPlayer playerIn) {
        this.func_75215_d(playerIn.field_71071_by.func_70445_o());
        dynamicContainer.func_75142_b();
        return StackHelper.empty();
    }
    
    public void func_75215_d(ItemStack stack) {
        if (StackHelper.isNonNull(stack)) {
            stack = stack.func_77946_l();
            StackHelper.setStackSize(stack, 1);
        }
        super.func_75215_d(stack);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return false;
    }
    
    public ItemStack func_75209_a(final int amount) {
        return StackHelper.empty();
    }
}
