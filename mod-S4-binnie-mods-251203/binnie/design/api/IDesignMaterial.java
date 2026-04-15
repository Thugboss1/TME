// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.api;

import net.minecraft.item.ItemStack;

public interface IDesignMaterial
{
    ItemStack getStack();
    
    ItemStack getStack(final boolean p0);
    
    String getDesignMaterialName();
    
    int getColour();
}
