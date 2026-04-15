// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface IGuiItemStackGroup extends IGuiIngredientGroup<ItemStack>
{
    void init(final int p0, final boolean p1, final int p2, final int p3);
    
    void set(final int p0, @Nullable final ItemStack p1);
    
    void addTooltipCallback(final ITooltipCallback<ItemStack> p0);
}
