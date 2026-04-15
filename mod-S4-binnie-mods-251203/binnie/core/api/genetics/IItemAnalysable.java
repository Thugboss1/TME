// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api.genetics;

import net.minecraft.item.ItemStack;

public interface IItemAnalysable
{
    boolean isAnalysed(final ItemStack p0);
    
    ItemStack analyse(final ItemStack p0);
    
    @Deprecated
    float getAnalyseTimeMult(final ItemStack p0);
}
