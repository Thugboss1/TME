// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.init;

import forestry.core.fluids.Fluids;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import binnie.extrabees.items.types.ExtraBeeItems;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import binnie.core.Binnie;
import forestry.api.recipes.RecipeManagers;
import binnie.extrabees.items.types.EnumPropolis;
import binnie.extrabees.items.types.EnumHoneyComb;
import binnie.extrabees.items.types.EnumHoneyDrop;
import binnie.core.Mods;
import binnie.extrabees.modules.ModuleCore;
import net.minecraftforge.fml.common.Loader;
import binnie.core.util.RecipeUtil;

public final class RecipeRegister
{
    private static final RecipeUtil RECIPE_UTIL;
    
    public static void doInitRecipes() {
        if (Loader.isModLoaded("ic2")) {
            RecipeRegister.RECIPE_UTIL.addRecipe("honey_crystal", ModuleCore.honeyCrystal.getCharged(0.0), "#@#", "@#@", "#@#", '@', Mods.Forestry.item("honey_drop"), '#', EnumHoneyDrop.ENERGY.get(1));
        }
        for (final EnumHoneyComb info : EnumHoneyComb.values()) {
            info.addRecipe();
        }
        for (final EnumHoneyDrop info2 : EnumHoneyDrop.values()) {
            info2.addRecipe();
        }
        for (final EnumPropolis info3 : EnumPropolis.values()) {
            info3.addRecipe();
        }
        addForestryRecipes();
        addMiscItemRecipes();
    }
    
    private static void addForestryRecipes() {
        RecipeManagers.carpenterManager.addRecipe(100, Binnie.LIQUID.getFluidStack("water", 2000), ItemStack.field_190927_a, new ItemStack(ModuleCore.dictionaryBees), new Object[] { "X#X", "YEY", "RDR", '#', Blocks.field_150410_aZ, 'X', Items.field_151043_k, 'Y', "ingotTin", 'R', Items.field_151137_ax, 'D', Items.field_151045_i, 'E', Items.field_151166_bC });
    }
    
    private static void addMiscItemRecipes() {
        final ItemStack lapisShard = ExtraBeeItems.LAPIS_SHARD.get(1);
        RecipeRegister.RECIPE_UTIL.addShapelessRecipe("lapis_from_shards", new ItemStack(Items.field_151100_aR, 1, 4), lapisShard, lapisShard, lapisShard, lapisShard);
        for (final ExtraBeeItems item : ExtraBeeItems.values()) {
            if (item.metalString != null) {
                ItemStack dust = null;
                ItemStack ingot = null;
                if (!OreDictionary.getOres("ingot" + item.metalString).isEmpty()) {
                    ingot = ((ItemStack)OreDictionary.getOres("ingot" + item.metalString).get(0)).func_77946_l();
                }
                if (!OreDictionary.getOres("dust" + item.metalString).isEmpty()) {
                    dust = ((ItemStack)OreDictionary.getOres("dust" + item.metalString).get(0)).func_77946_l();
                }
                final ItemStack input = item.get(1);
                if (dust != null) {
                    RecipeRegister.RECIPE_UTIL.addShapelessRecipe(item.getModelPath() + "_dust", dust, input, input, input, input);
                }
                else if (ingot != null) {
                    RecipeRegister.RECIPE_UTIL.addShapelessRecipe(item.getModelPath() + "_ingot", ingot, input, input, input, input, input, input, input, input, input);
                }
                else if (item == ExtraBeeItems.COAL_DUST) {
                    RecipeRegister.RECIPE_UTIL.addShapelessRecipe("coal_dust_to_coal", new ItemStack(Items.field_151044_h), input, input, input, input);
                }
            }
            else if (item.gemString != null) {
                ItemStack gem = null;
                if (!OreDictionary.getOres("gem" + item.gemString).isEmpty()) {
                    gem = (ItemStack)OreDictionary.getOres("gem" + item.gemString).get(0);
                }
                final ItemStack input2 = item.get(1);
                if (gem != null) {
                    RecipeRegister.RECIPE_UTIL.addShapelessRecipe(item.getModelPath() + "_gem", gem.func_77946_l(), input2, input2, input2, input2, input2, input2, input2, input2, input2);
                }
            }
        }
        final Item woodGear = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("buildcraftcore", "gear_wood"));
        ItemStack gear;
        if (woodGear != null) {
            gear = new ItemStack(woodGear, 1);
        }
        else {
            gear = new ItemStack(Blocks.field_150344_f, 1);
        }
        RecipeManagers.carpenterManager.addRecipe(100, Fluids.FOR_HONEY.getFluid(500), ItemStack.field_190927_a, ExtraBeeItems.SCENTED_GEAR.get(1), new Object[] { " j ", "bgb", " p ", 'j', Mods.Forestry.item("royal_jelly"), 'b', Mods.Forestry.item("beeswax"), 'p', Mods.Forestry.item("pollen"), 'g', gear });
    }
    
    static {
        RECIPE_UTIL = new RecipeUtil("extrabees");
    }
}
