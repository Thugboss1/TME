// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import net.minecraft.util.NonNullList;
import java.util.Collections;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import java.util.List;

public class OreDictionaryUtil
{
    public static final String GRAIN_BARLEY = "seedBarley";
    public static final String GRAIN_WHEAT = "seedWheat";
    public static final String GRAIN_RYE = "seedRye";
    public static final String GRAIN_CORN = "seedCorn";
    public static final String GRAIN_ROASTED = "seedRoasted";
    public static final String HOPS = "cropHops";
    
    private OreDictionaryUtil() {
    }
    
    public static List<ItemStack> getOres(final int oreId) {
        final String oreName = OreDictionary.getOreName(oreId);
        if (OreDictionary.doesOreNameExist(oreName)) {
            return (List<ItemStack>)OreDictionary.getOres(oreName);
        }
        return Collections.emptyList();
    }
    
    public static NonNullList<ItemStack> getOres(final String oreName) {
        return (NonNullList<ItemStack>)OreDictionary.getOres(oreName);
    }
    
    public static boolean hasOreId(final ItemStack itemStack, final int oreId) {
        final int[] oreIds = OreDictionary.getOreIDs(itemStack);
        return contains(oreIds, oreId);
    }
    
    public static boolean hasOreName(final ItemStack itemStack, final String oreName) {
        final int[] oreIds = OreDictionary.getOreIDs(itemStack);
        final int oreId = OreDictionary.getOreID(oreName);
        return contains(oreIds, oreId);
    }
    
    private static boolean contains(final int[] array, final int value) {
        for (final int arrayValue : array) {
            if (arrayValue == value) {
                return true;
            }
        }
        return false;
    }
}
