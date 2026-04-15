// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

public interface IBloodPotionCategory
{
    void addItem(final Item p0);
    
    void addItem(final Block p0);
    
    void addItemExact(@Nonnull final ItemStack p0);
    
    void addItems(final Object... p0);
    
    boolean containsItem(@Nonnull final ItemStack p0);
    
    List<IBloodPotionRegistry.WeightedEffect> getEffectsCopy();
    
    String getUnlocDescription();
}
