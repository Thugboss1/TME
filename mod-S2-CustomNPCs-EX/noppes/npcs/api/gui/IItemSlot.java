// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.gui;

import net.minecraft.inventory.Slot;
import noppes.npcs.api.item.IItemStack;

public interface IItemSlot extends ICustomGuiComponent
{
    boolean hasStack();
    
    IItemStack getStack();
    
    IItemSlot setStack(final IItemStack p0);
    
    Slot getMCSlot();
}
