// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.ingredients;

import mekanism.common.OreDictCache;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class OredictMekIngredient implements IMekanismIngredient<ItemStack>
{
    private final String oreDict;
    
    public OredictMekIngredient(@Nonnull final String oreDict) {
        this.oreDict = oreDict;
    }
    
    @Nonnull
    @Override
    public List<ItemStack> getMatching() {
        return OreDictCache.getOreDictStacks(this.oreDict, false);
    }
    
    @Override
    public boolean contains(@Nonnull final ItemStack stack) {
        return OreDictCache.getOreDictName(stack).contains(this.oreDict);
    }
    
    @Override
    public int hashCode() {
        return this.oreDict.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof OredictMekIngredient && this.oreDict.equals(((OredictMekIngredient)obj).oreDict);
    }
}
