// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.api;

import net.minecraft.item.ItemStack;

public interface IDesignerType
{
    IDesignSystem getSystem();
    
    ItemStack getBlock(final IDesignMaterial p0, final IDesignMaterial p1, final IDesign p2);
    
    String getMaterialTooltip();
    
    ItemStack getDisplayStack(final IDesign p0);
    
    String getName();
}
