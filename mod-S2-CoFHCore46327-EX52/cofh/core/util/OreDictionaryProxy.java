// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

import com.google.common.primitives.Ints;
import java.util.List;
import com.google.common.base.Strings;
import cofh.core.util.helpers.ItemHelper;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;

public class OreDictionaryProxy
{
    public ItemStack getOre(final String oreName, final int amount) {
        if (!this.oreNameExists(oreName)) {
            return ItemStack.field_190927_a;
        }
        return ItemHelper.cloneStack((ItemStack)OreDictionary.getOres(oreName, false).get(0), amount);
    }
    
    public int getOreID(final ItemStack stack) {
        return this.getOreID(this.getOreName(stack));
    }
    
    public int getOreID(final String oreName) {
        if (Strings.isNullOrEmpty(oreName)) {
            return -1;
        }
        return OreDictionary.getOreID(oreName);
    }
    
    public List<Integer> getAllOreIDs(final ItemStack stack) {
        return Ints.asList(OreDictionary.getOreIDs(stack));
    }
    
    public String getOreName(final ItemStack stack) {
        final int[] ids = OreDictionary.getOreIDs(stack);
        if (ids != null && ids.length >= 1) {
            return OreDictionary.getOreName(ids[0]);
        }
        return "";
    }
    
    public String getOreName(final int oreID) {
        return OreDictionary.getOreName(oreID);
    }
    
    public boolean isOreIDEqual(final ItemStack stack, final int oreID) {
        return this.getOreID(stack) == oreID;
    }
    
    public boolean isOreNameEqual(final ItemStack stack, final String oreName) {
        return OreDictionary.getOreName(this.getOreID(stack)).equals(oreName);
    }
    
    public boolean oreNameExists(final String oreName) {
        return OreDictionary.doesOreNameExist(oreName) && OreDictionary.getOres(oreName, false).size() > 0;
    }
}
