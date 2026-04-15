// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments;

import net.minecraft.item.ItemStack;

public interface IStuffable
{
    void stuffItem(final ItemStack p0);
    
    boolean canStuff();
    
    boolean isStuffed();
}
