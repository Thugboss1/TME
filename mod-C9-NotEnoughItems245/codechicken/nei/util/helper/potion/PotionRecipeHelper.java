// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util.helper.potion;

import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import java.util.Iterator;
import codechicken.nei.util.LogHelper;
import net.minecraft.init.Items;
import codechicken.lib.reflect.ReflectionManager;
import net.minecraftforge.registries.IRegistryDelegate;
import net.minecraft.potion.PotionHelper;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.potion.PotionType;
import net.minecraft.item.Item;
import java.util.ArrayList;
import codechicken.lib.reflect.ObfMapping;

public class PotionRecipeHelper
{
    private static final ObfMapping f_input;
    private static final ObfMapping f_output;
    private static ArrayList<IPotionRecipe> allRecipes;
    private static ArrayList<IPotionRecipe> normalRecipes;
    private static ArrayList<IPotionRecipe> splashRecipes;
    private static ArrayList<IPotionRecipe> lingeringRecipes;
    
    public static void addNormalRecipe(final Item potionItem, final PotionType input, final Ingredient ingredient, final PotionType output) {
        final IPotionRecipe recipe = new PotionTypeRecipe(PotionUtils.func_185188_a(new ItemStack(potionItem), input), ingredient, output);
        PotionRecipeHelper.normalRecipes.add(recipe);
        PotionRecipeHelper.allRecipes.add(recipe);
    }
    
    public static void addNormalRecipe(final IPotionRecipe recipe) {
        PotionRecipeHelper.normalRecipes.add(recipe);
    }
    
    public static void addSplashRecipe(final Item potionItem, final PotionType input, final Ingredient ingredient, final PotionType output) {
        final IPotionRecipe recipe = new PotionTypeRecipe(PotionUtils.func_185188_a(new ItemStack(potionItem), input), ingredient, output);
        PotionRecipeHelper.splashRecipes.add(recipe);
        PotionRecipeHelper.allRecipes.add(recipe);
    }
    
    public static void addSplashRecipe(final IPotionRecipe recipe) {
        PotionRecipeHelper.splashRecipes.add(recipe);
    }
    
    public static void addLingeringRecipe(final Item potionItem, final PotionType input, final Ingredient ingredient, final PotionType output) {
        final IPotionRecipe recipe = new PotionTypeRecipe(PotionUtils.func_185188_a(new ItemStack(potionItem), input), ingredient, output);
        PotionRecipeHelper.lingeringRecipes.add(recipe);
        PotionRecipeHelper.allRecipes.add(recipe);
    }
    
    public static void addLingeringRecipe(final IPotionRecipe recipe) {
        PotionRecipeHelper.lingeringRecipes.add(recipe);
    }
    
    public static void init() {
        try {
            for (final PotionHelper.MixPredicate<PotionType> entry : PotionHelper.field_185213_a) {
                final PotionType input = (PotionType)((IRegistryDelegate)ReflectionManager.getField(PotionRecipeHelper.f_input, (Object)entry, (Class)IRegistryDelegate.class)).get();
                final Ingredient ingredient = entry.field_185199_b;
                final PotionType output = (PotionType)((IRegistryDelegate)ReflectionManager.getField(PotionRecipeHelper.f_output, (Object)entry, (Class)IRegistryDelegate.class)).get();
                addNormalRecipe((Item)Items.field_151068_bn, input, ingredient, output);
                addSplashRecipe((Item)Items.field_185155_bH, input, ingredient, output);
                addLingeringRecipe((Item)Items.field_185156_bI, input, ingredient, output);
            }
            for (final IPotionRecipe recipe : PotionRecipeHelper.normalRecipes) {
                final IPotionRecipe upgradeRecipe = new PotionUpgradeRecipe(recipe.getRecipeOutput(), Ingredient.func_193368_a(new Item[] { Items.field_151016_H }), (Item)Items.field_185155_bH);
                PotionRecipeHelper.allRecipes.add(upgradeRecipe);
            }
            for (final IPotionRecipe recipe : PotionRecipeHelper.splashRecipes) {
                final IPotionRecipe upgradeRecipe = new PotionUpgradeRecipe(recipe.getRecipeOutput(), Ingredient.func_193368_a(new Item[] { Items.field_185157_bK }), (Item)Items.field_185156_bI);
                PotionRecipeHelper.allRecipes.add(upgradeRecipe);
            }
        }
        catch (final Exception e) {
            LogHelper.error((Object)"Unable to load potion recipes!");
            e.printStackTrace();
        }
    }
    
    public static List<IPotionRecipe> getRecipes() {
        return PotionRecipeHelper.allRecipes;
    }
    
    public static PotionType getPotionTypeFromStack(final ItemStack itemStack) {
        if (itemStack.func_77942_o()) {
            final NBTTagCompound tagCompound = itemStack.func_77978_p();
            if (tagCompound.func_74764_b("Potion")) {
                final String potion = tagCompound.func_74779_i("Potion");
                final PotionType type = PotionType.func_185168_a(potion);
                if (type != null) {
                    return type;
                }
            }
        }
        return null;
    }
    
    static {
        f_input = new ObfMapping("net/minecraft/potion/PotionHelper$MixPredicate", "field_185198_a");
        f_output = new ObfMapping("net/minecraft/potion/PotionHelper$MixPredicate", "field_185200_c");
        PotionRecipeHelper.allRecipes = new ArrayList<IPotionRecipe>();
        PotionRecipeHelper.normalRecipes = new ArrayList<IPotionRecipe>();
        PotionRecipeHelper.splashRecipes = new ArrayList<IPotionRecipe>();
        PotionRecipeHelper.lingeringRecipes = new ArrayList<IPotionRecipe>();
    }
}
