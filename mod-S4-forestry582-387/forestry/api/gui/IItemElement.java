// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import net.minecraft.item.ItemStack;

public interface IItemElement extends IGuiElement
{
    ItemStack getStack();
    
    IItemElement setStack(final ItemStack p0);
}
