// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.brewing;

import net.minecraft.potion.PotionUtils;
import net.minecraft.init.PotionTypes;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import java.util.Iterator;
import java.util.Collection;
import java.util.Set;
import java.util.HashSet;
import mezz.jei.Internal;
import java.util.HashMap;
import mezz.jei.collect.SetMultiMap;
import java.util.Map;
import net.minecraft.item.ItemStack;

public class BrewingRecipeUtil
{
    public static final ItemStack POTION;
    public static final ItemStack WATER_BOTTLE;
    private final Map<String, Integer> brewingStepCache;
    private final SetMultiMap<String, String> potionMap;
    
    public BrewingRecipeUtil() {
        this.brewingStepCache = new HashMap<String, Integer>();
        this.potionMap = new SetMultiMap<String, String>();
        this.clearCache();
    }
    
    public void addRecipe(final ItemStack inputPotion, final ItemStack outputPotion) {
        final String potionInputUid = Internal.getStackHelper().getUniqueIdentifierForStack(inputPotion);
        final String potionOutputUid = Internal.getStackHelper().getUniqueIdentifierForStack(outputPotion);
        this.potionMap.put(potionOutputUid, potionInputUid);
        this.clearCache();
    }
    
    public int getBrewingSteps(final ItemStack outputPotion) {
        final String potionInputUid = Internal.getStackHelper().getUniqueIdentifierForStack(outputPotion);
        return this.getBrewingSteps(potionInputUid, new HashSet<String>());
    }
    
    private void clearCache() {
        if (this.brewingStepCache.size() != 1) {
            this.brewingStepCache.clear();
            final String waterBottleUid = Internal.getStackHelper().getUniqueIdentifierForStack(BrewingRecipeUtil.WATER_BOTTLE);
            this.brewingStepCache.put(waterBottleUid, 0);
        }
    }
    
    private int getBrewingSteps(final String potionOutputUid, final Set<String> previousSteps) {
        Integer brewingSteps = this.brewingStepCache.get(potionOutputUid);
        if (brewingSteps == null) {
            previousSteps.add(potionOutputUid);
            final Collection<String> prevPotions = this.potionMap.get(potionOutputUid);
            if (!prevPotions.isEmpty()) {
                int minPrevSteps = Integer.MAX_VALUE;
                for (final String prevPotion : prevPotions) {
                    if (!previousSteps.contains(prevPotion)) {
                        final int prevSteps = this.getBrewingSteps(prevPotion, previousSteps);
                        minPrevSteps = Math.min(minPrevSteps, prevSteps);
                    }
                }
                if (minPrevSteps < Integer.MAX_VALUE) {
                    brewingSteps = minPrevSteps + 1;
                    this.brewingStepCache.put(potionOutputUid, brewingSteps);
                }
            }
        }
        if (brewingSteps == null) {
            return Integer.MAX_VALUE;
        }
        return brewingSteps;
    }
    
    static {
        POTION = new ItemStack((Item)Items.field_151068_bn);
        WATER_BOTTLE = PotionUtils.func_185188_a(BrewingRecipeUtil.POTION.func_77946_l(), PotionTypes.field_185230_b);
    }
}
