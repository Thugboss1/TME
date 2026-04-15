// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.core.registry;

import java.util.HashMap;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import java.util.Map;
import WayofTime.bloodmagic.recipe.LivingArmourDowngradeRecipe;
import java.util.List;

public class LivingArmourDowngradeRecipeRegistry
{
    private static List<LivingArmourDowngradeRecipe> recipeList;
    private static Map<ItemStack, Map<Integer, List<ITextComponent>>> dialogueMap;
    
    public static void registerRecipe(final LivingArmourDowngradeRecipe recipe) {
        LivingArmourDowngradeRecipeRegistry.recipeList.add(recipe);
    }
    
    public static void registerDialog(final ItemStack keyStack, final Map<Integer, List<ITextComponent>> map) {
        LivingArmourDowngradeRecipeRegistry.dialogueMap.put(keyStack, map);
    }
    
    public static List<ITextComponent> getDialogForProcessTick(final ItemStack keyStack, final int tick) {
        for (final Map.Entry<ItemStack, Map<Integer, List<ITextComponent>>> entry : LivingArmourDowngradeRecipeRegistry.dialogueMap.entrySet()) {
            final ItemStack key = entry.getKey();
            if (OreDictionary.itemMatches(key, keyStack, false)) {
                final Map<Integer, List<ITextComponent>> map = entry.getValue();
                if (map.containsKey(tick)) {
                    return map.get(tick);
                }
                continue;
            }
        }
        return null;
    }
    
    public static void registerRecipe(final LivingArmourUpgrade upgrade, final ItemStack keyStack, final Object... recipe) {
        registerRecipe(new LivingArmourDowngradeRecipe(upgrade, keyStack, recipe));
    }
    
    public static LivingArmourDowngradeRecipe getMatchingRecipe(final ItemStack keyStack, final List<ItemStack> itemList, final World world, final BlockPos pos) {
        for (final LivingArmourDowngradeRecipe recipe : LivingArmourDowngradeRecipeRegistry.recipeList) {
            if (recipe.matches(keyStack, itemList, world, pos)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static List<LivingArmourDowngradeRecipe> getRecipeList() {
        return new ArrayList<LivingArmourDowngradeRecipe>(LivingArmourDowngradeRecipeRegistry.recipeList);
    }
    
    static {
        LivingArmourDowngradeRecipeRegistry.recipeList = new ArrayList<LivingArmourDowngradeRecipe>();
        LivingArmourDowngradeRecipeRegistry.dialogueMap = new HashMap<ItemStack, Map<Integer, List<ITextComponent>>>();
    }
}
