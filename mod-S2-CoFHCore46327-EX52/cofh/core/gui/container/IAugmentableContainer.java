// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.container;

import net.minecraft.inventory.Slot;

public interface IAugmentableContainer
{
    void setAugmentLock(final boolean p0);
    
    Slot[] getAugmentSlots();
}
