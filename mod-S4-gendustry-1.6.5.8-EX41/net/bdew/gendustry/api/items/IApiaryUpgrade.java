// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api.items;

import net.bdew.gendustry.api.ApiaryModifiers;
import java.util.List;
import net.minecraft.item.ItemStack;

public interface IApiaryUpgrade
{
    String getDisplayName(final ItemStack p0);
    
    List<String> getDisplayDetails(final ItemStack p0);
    
    long getStackingId(final ItemStack p0);
    
    int getMaxNumber(final ItemStack p0);
    
    void applyModifiers(final ApiaryModifiers p0, final ItemStack p1);
}
