// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.item.ItemStack;

public interface ILeafProvider
{
    void init(final IAlleleTreeSpecies p0);
    
    ItemStack getDecorativeLeaves();
}
