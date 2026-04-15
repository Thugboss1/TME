// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import net.minecraft.potion.PotionType;
import cofh.thermalexpansion.util.managers.machine.BrewerManager;
import net.minecraft.init.PotionTypes;
import java.util.Collections;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Arrays;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.thermalexpansion.util.managers.machine.SmelterManager;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;
import java.util.Locale;
import net.minecraft.item.EnumDyeColor;
import cofh.core.util.helpers.ColorHelper;
import net.minecraft.block.Block;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.init.Blocks;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;

public class PluginQuark extends PluginTEBase
{
    public static final String MOD_ID = "quark";
    public static final String MOD_NAME = "Quark";
    
    public PluginQuark() {
        super("quark", "Quark");
    }
    
    @Override
    public void initializeDelegate() {
        int energy = 4000;
        PulverizerManager.addRecipe(energy, this.getItemStack("biotite_ore", 1), this.getItemStack("biotite", 3, 0), new ItemStack(Items.field_151079_bi), 5);
        PulverizerManager.addRecipe(energy, this.getItemStack("blaze_lantern", 1), new ItemStack(Items.field_151065_br, 16));
        PulverizerManager.addRecipe(energy, this.getItemStack("biome_cobblestone", 1, 0), new ItemStack(Blocks.field_150351_n), new ItemStack(Items.field_151065_br), 5);
        PulverizerManager.addRecipe(energy, this.getItemStack("biome_cobblestone", 1, 1), new ItemStack(Blocks.field_150351_n), ItemMaterial.dustBlizz, 5);
        energy = 3000;
        PulverizerManager.addRecipe(energy, this.getItemStack("soul_sandstone", 1), ItemHelper.cloneStack(Blocks.field_150425_aM, 2), ItemMaterial.dustSulfur, 40);
        for (int i = 0; i < 2; ++i) {
            PulverizerManager.addRecipe(energy, this.getItemStack("biotite_block", 1, i), this.getItemStack("biotite", 4, 0));
            PulverizerManager.addRecipe(energy, this.getItemStack("sandstone_new", 1, i), new ItemStack((Block)Blocks.field_150354_m, 2), ItemMaterial.dustNiter, 40);
            PulverizerManager.addRecipe(energy, this.getItemStack("sandstone_new", 1, 2 + i), new ItemStack((Block)Blocks.field_150354_m, 2, 1), ItemMaterial.dustNiter, 40);
            PulverizerManager.addRecipe(energy, this.getItemStack("sandstone_new", 1, 4 + i), new ItemStack(Blocks.field_150425_aM, 2), ItemMaterial.dustSulfur, 40);
        }
        PulverizerManager.addRecipe(energy, this.getItemStack("soul_sandstone_stairs", 1), new ItemStack(Blocks.field_150425_aM, 2), ItemMaterial.dustSulfur, 20);
        PulverizerManager.addRecipe(energy, this.getItemStack("biotite_stairs", 1), this.getItemStack("biotite", 3, 0));
        PulverizerManager.addRecipe(energy, this.getItemStack("sandstone_bricks_stairs", 1), new ItemStack((Block)Blocks.field_150354_m, 2), ItemMaterial.dustNiter, 20);
        PulverizerManager.addRecipe(energy, this.getItemStack("red_sandstone_bricks_stairs", 1), new ItemStack((Block)Blocks.field_150354_m, 2, 1), ItemMaterial.dustNiter, 20);
        PulverizerManager.addRecipe(energy, this.getItemStack("soul_sandstone_bricks_stairs", 1), new ItemStack(Blocks.field_150425_aM, 2), ItemMaterial.dustSulfur, 20);
        PulverizerManager.addRecipe(energy / 2, this.getItemStack("soul_sandstone_slab", 1), new ItemStack(Blocks.field_150425_aM), ItemMaterial.dustSulfur, 20);
        PulverizerManager.addRecipe(energy / 2, this.getItemStack("biotite_slab", 1), this.getItemStack("biotite", 2, 0));
        PulverizerManager.addRecipe(energy / 2, this.getItemStack("sandstone_smooth_slab", 1), new ItemStack((Block)Blocks.field_150354_m), ItemMaterial.dustNiter, 20);
        PulverizerManager.addRecipe(energy / 2, this.getItemStack("sandstone_bricks_slab", 1), new ItemStack((Block)Blocks.field_150354_m), ItemMaterial.dustNiter, 20);
        PulverizerManager.addRecipe(energy / 2, this.getItemStack("red_sandstone_smooth_slab", 1), new ItemStack((Block)Blocks.field_150354_m, 1, 1), ItemMaterial.dustNiter, 20);
        PulverizerManager.addRecipe(energy / 2, this.getItemStack("red_sandstone_bricks_slab", 1), new ItemStack((Block)Blocks.field_150354_m, 1, 1), ItemMaterial.dustNiter, 20);
        PulverizerManager.addRecipe(energy / 2, this.getItemStack("soul_sandstone_smooth_slab", 1), new ItemStack(Blocks.field_150425_aM), ItemMaterial.dustSulfur, 20);
        PulverizerManager.addRecipe(energy / 2, this.getItemStack("soul_sandstone_bricks_slab", 1), new ItemStack(Blocks.field_150425_aM), ItemMaterial.dustSulfur, 20);
        final int[] dyeChance = new int[ColorHelper.WOOL_COLOR_CONFIG.length];
        for (int j = 0; j < ColorHelper.WOOL_COLOR_CONFIG.length; ++j) {
            dyeChance[j] = 10;
        }
        dyeChance[EnumDyeColor.WHITE.func_176765_a()] = 0;
        dyeChance[EnumDyeColor.BROWN.func_176765_a()] = 0;
        dyeChance[EnumDyeColor.BLUE.func_176765_a()] = 0;
        dyeChance[EnumDyeColor.BLACK.func_176765_a()] = 0;
        final ItemStack stringStack = ItemHelper.cloneStack(Items.field_151007_F, 4);
        final ItemStack brickStack = ItemHelper.cloneStack(Items.field_151118_aC, 3);
        for (int k = 0; k < ColorHelper.WOOL_COLOR_CONFIG.length; ++k) {
            if (dyeChance[k] > 0) {
                PulverizerManager.addRecipe(energy, this.getItemStack("quilted_wool", 1, k), stringStack, new ItemStack(Items.field_151100_aR, 1, 15 - k), dyeChance[k]);
                PulverizerManager.addRecipe(energy / 2, this.getItemStack("colored_flowerpot_" + ColorHelper.WOOL_COLOR_CONFIG[k].toLowerCase(Locale.ENGLISH), 1), brickStack, new ItemStack(Items.field_151100_aR, 1, 15 - k), dyeChance[k]);
            }
            else {
                PulverizerManager.addRecipe(energy, this.getItemStack("quilted_wool", 1, k), stringStack);
                PulverizerManager.addRecipe(energy / 2, this.getItemStack("colored_flowerpot_" + ColorHelper.WOOL_COLOR_CONFIG[k].toLowerCase(Locale.ENGLISH), 1), brickStack);
            }
        }
        SawmillManager.addBookshelfRecipe(this.getItemStack("custom_bookshelf", 1, 0), new ItemStack(Blocks.field_150344_f, 1, 1));
        SawmillManager.addBookshelfRecipe(this.getItemStack("custom_bookshelf", 1, 1), new ItemStack(Blocks.field_150344_f, 1, 2));
        SawmillManager.addBookshelfRecipe(this.getItemStack("custom_bookshelf", 1, 2), new ItemStack(Blocks.field_150344_f, 1, 3));
        SawmillManager.addBookshelfRecipe(this.getItemStack("custom_bookshelf", 1, 3), new ItemStack(Blocks.field_150344_f, 1, 4));
        SawmillManager.addBookshelfRecipe(this.getItemStack("custom_bookshelf", 1, 4), new ItemStack(Blocks.field_150344_f, 1, 5));
        SawmillManager.addChestRecipe(this.getItemStack("custom_chest", 1, 0), new ItemStack(Blocks.field_150344_f, 1, 1));
        SawmillManager.addChestRecipe(this.getItemStack("custom_chest", 1, 1), new ItemStack(Blocks.field_150344_f, 1, 2));
        SawmillManager.addChestRecipe(this.getItemStack("custom_chest", 1, 2), new ItemStack(Blocks.field_150344_f, 1, 3));
        SawmillManager.addChestRecipe(this.getItemStack("custom_chest", 1, 3), new ItemStack(Blocks.field_150344_f, 1, 4));
        SawmillManager.addChestRecipe(this.getItemStack("custom_chest", 1, 4), new ItemStack(Blocks.field_150344_f, 1, 5));
        SawmillManager.addChestRecipe(this.getItemStack("custom_chest_trap", 1, 0), new ItemStack(Blocks.field_150344_f, 1, 1));
        SawmillManager.addChestRecipe(this.getItemStack("custom_chest_trap", 1, 1), new ItemStack(Blocks.field_150344_f, 1, 2));
        SawmillManager.addChestRecipe(this.getItemStack("custom_chest_trap", 1, 2), new ItemStack(Blocks.field_150344_f, 1, 3));
        SawmillManager.addChestRecipe(this.getItemStack("custom_chest_trap", 1, 3), new ItemStack(Blocks.field_150344_f, 1, 4));
        SawmillManager.addChestRecipe(this.getItemStack("custom_chest_trap", 1, 4), new ItemStack(Blocks.field_150344_f, 1, 5));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_white_stairs"), this.getItemStack("stained_planks", 1, 0));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_orange_stairs"), this.getItemStack("stained_planks", 1, 1));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_magenta_stairs"), this.getItemStack("stained_planks", 1, 2));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_light_blue_stairs"), this.getItemStack("stained_planks", 1, 3));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_yellow_stairs"), this.getItemStack("stained_planks", 1, 4));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_lime_stairs"), this.getItemStack("stained_planks", 1, 5));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_pink_stairs"), this.getItemStack("stained_planks", 1, 6));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_gray_stairs"), this.getItemStack("stained_planks", 1, 7));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_silver_stairs"), this.getItemStack("stained_planks", 1, 8));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_cyan_stairs"), this.getItemStack("stained_planks", 1, 9));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_purple_stairs"), this.getItemStack("stained_planks", 1, 10));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_blue_stairs"), this.getItemStack("stained_planks", 1, 11));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_brown_stairs"), this.getItemStack("stained_planks", 1, 12));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_green_stairs"), this.getItemStack("stained_planks", 1, 13));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_red_stairs"), this.getItemStack("stained_planks", 1, 14));
        SawmillManager.addStairsRecipe(this.getItemStack("stained_planks_black_stairs"), this.getItemStack("stained_planks", 1, 15));
        SawmillManager.addTrapdoorRecipe(this.getItemStack("spruce_trapdoor"), new ItemStack(Blocks.field_150344_f, 1, 1));
        SawmillManager.addTrapdoorRecipe(this.getItemStack("birch_trapdoor"), new ItemStack(Blocks.field_150344_f, 1, 2));
        SawmillManager.addTrapdoorRecipe(this.getItemStack("jungle_trapdoor"), new ItemStack(Blocks.field_150344_f, 1, 3));
        SawmillManager.addTrapdoorRecipe(this.getItemStack("acacia_trapdoor"), new ItemStack(Blocks.field_150344_f, 1, 4));
        SawmillManager.addTrapdoorRecipe(this.getItemStack("dark_oak_trapdoor"), new ItemStack(Blocks.field_150344_f, 1, 5));
        energy = 1500;
        for (int i = 0; i < ColorHelper.WOOL_COLOR_CONFIG.length; ++i) {
            SawmillManager.addRecipe(energy, this.getItemStack("colored_item_frame", 1, i), new ItemStack(Items.field_151116_aA), ItemHelper.cloneStack(ItemMaterial.dustWood, 2));
        }
        energy = 4000;
        SmelterManager.addRecycleRecipe(energy, this.getItemStack("iron_ladder", 1, 0), new ItemStack(Items.field_191525_da), 3, false);
        ItemStack glowshroom = this.getItemStack("glowshroom");
        InsolatorManager.addDefaultRecipe(glowshroom, ItemHelper.cloneStack(glowshroom, 2), ItemStack.field_190927_a, 0);
        final ItemStack pirateHat = this.getItemStack("pirate_hat", 1, 0);
        final ItemStack soulBead = this.getItemStack("soul_bead", 1, 0);
        CentrifugeManager.addDefaultMobRecipe("quark:ashen", Arrays.asList(new ItemStack(Items.field_151032_g, 2), new ItemStack(Items.field_151103_aS, 2)), Arrays.asList(50, 50), 5);
        CentrifugeManager.addDefaultMobRecipe("quark:dweller", Arrays.asList(new ItemStack(Items.field_151078_bh, 2), new ItemStack(Items.field_151042_j), new ItemStack(Items.field_151174_bG)), Arrays.asList(50, 2, 2), 5);
        CentrifugeManager.addDefaultMobRecipe("quark:pirate", Arrays.asList(new ItemStack(Items.field_151032_g, 2), new ItemStack(Items.field_151103_aS, 2), pirateHat), Arrays.asList(50, 50, 2), 5);
        CentrifugeManager.addDefaultMobRecipe("quark:wraith", Collections.singletonList(soulBead), Collections.singletonList(100), 5);
        glowshroom = this.getItemStack("glowshroom");
        final PotionType danger_sight = this.getPotionType("danger_sight", "");
        final PotionType danger_sight_long = this.getPotionType("danger_sight", "long");
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185230_b, glowshroom, PotionTypes.field_185231_c);
        BrewerManager.addDefaultPotionRecipes(PotionTypes.field_185233_e, glowshroom, danger_sight);
        BrewerManager.addDefaultPotionRecipes(danger_sight, new ItemStack(Items.field_151137_ax), danger_sight_long);
    }
}
