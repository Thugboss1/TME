// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api.blocks;

import net.minecraft.item.ItemStack;
import java.util.Map;

public interface IAdvancedMutatron extends IMutatron
{
    Map<Integer, ItemStack> getPossibleMutations();
    
    void setMutation(final int p0);
}
