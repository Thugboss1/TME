// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraftforge.items.IItemHandler;

public class WidgetSlotReadOnly extends WidgetSlotItemHandler implements ISlotClick
{
    public WidgetSlotReadOnly(final IItemHandler itemHandler, final int index, final int xPosition, final int yPosition) {
        super(itemHandler, index, xPosition, yPosition);
    }
    
    @Override
    public ItemStack slotClick(final DynamicContainer dynamicContainer, final int slotId, final int clickedButton, final ClickType mode, final EntityPlayer playerIn) {
        return StackHelper.empty();
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return false;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
}
