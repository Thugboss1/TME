// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.oredict;

import java.util.ArrayList;
import java.util.List;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import cofh.core.util.OreDictionaryProxy;

public class OreDictionaryArbiterProxy extends OreDictionaryProxy
{
    @Override
    public final ItemStack getOre(final String oreName, final int amount) {
        if (OreDictionaryArbiter.getOres(oreName) == null) {
            return ItemStack.field_190927_a;
        }
        return ItemHelper.cloneStack(OreDictionaryArbiter.getOres(oreName).get(0), amount);
    }
    
    @Override
    public final int getOreID(final ItemStack stack) {
        return OreDictionaryArbiter.getOreID(stack);
    }
    
    @Override
    public final int getOreID(final String oreName) {
        return OreDictionaryArbiter.getOreID(oreName);
    }
    
    @Override
    public List<Integer> getAllOreIDs(final ItemStack stack) {
        return OreDictionaryArbiter.getAllOreIDs(stack);
    }
    
    @Override
    public final String getOreName(final ItemStack stack) {
        return OreDictionaryArbiter.getOreName(OreDictionaryArbiter.getOreID(stack));
    }
    
    @Override
    public final String getOreName(final int oreID) {
        return OreDictionaryArbiter.getOreName(oreID);
    }
    
    @Override
    public final boolean isOreIDEqual(final ItemStack stack, final int oreID) {
        return OreDictionaryArbiter.getOreID(stack) == oreID;
    }
    
    @Override
    public final boolean isOreNameEqual(final ItemStack stack, final String oreName) {
        return OreDictionaryArbiter.getOreName(OreDictionaryArbiter.getOreID(stack)).equals(oreName);
    }
    
    @Override
    public final boolean oreNameExists(final String oreName) {
        final ArrayList<ItemStack> ores = OreDictionaryArbiter.getOres(oreName);
        return ores != null && ores.size() > 0;
    }
}
