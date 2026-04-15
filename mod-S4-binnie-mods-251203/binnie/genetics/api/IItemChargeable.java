// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.api;

import javax.annotation.Nullable;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.item.ItemStack;

public interface IItemChargeable
{
    int getCharges(final ItemStack p0);
    
    int getMaxCharges(final ItemStack p0);
    
    @Nullable
    ISpeciesRoot getSpeciesRoot(final ItemStack p0);
}
