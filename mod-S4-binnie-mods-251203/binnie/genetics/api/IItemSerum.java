// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.api;

import javax.annotation.Nullable;
import binnie.core.api.genetics.IGene;
import net.minecraft.item.ItemStack;

public interface IItemSerum extends IItemChargeable
{
    IGene[] getGenes(final ItemStack p0);
    
    @Nullable
    IGene getGene(final ItemStack p0, final int p1);
    
    ItemStack addGene(final ItemStack p0, final IGene p1);
}
