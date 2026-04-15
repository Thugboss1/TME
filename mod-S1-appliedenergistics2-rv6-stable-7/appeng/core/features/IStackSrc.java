// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public interface IStackSrc
{
    ItemStack stack(final int p0);
    
    Item getItem();
    
    int getDamage();
    
    boolean isEnabled();
}
