// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting;

import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.init.Blocks;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import vazkii.botania.api.recipe.RecipeManaInfusion;

public class ModManaDimensionRecipe
{
    public static RecipeManaInfusion enderPearlRecipe;
    public static RecipeManaInfusion chorusRecipe;
    public static RecipeManaInfusion endStoneRecipe;
    public static RecipeManaInfusion shulkerShellRecipe;
    public static RecipeManaInfusion netherRackRecipe;
    public static RecipeManaInfusion quartzRecipe;
    public static RecipeManaInfusion soulSandRecipe;
    public static RecipeManaInfusion blazeRodRecipe;
    public static RecipeManaInfusion totemRecipe;
    public static RecipeManaInfusion elytraRecipe;
    private static int tier1;
    private static int tier3;
    private static int tier4;
    
    public static void init() {
        ModManaDimensionRecipe.enderPearlRecipe = ExtraBotanyAPI.registerManaDimensionRecipe(new ItemStack(Items.field_151079_bi), "gemDiamond", ModManaDimensionRecipe.tier3);
        ModManaDimensionRecipe.shulkerShellRecipe = ExtraBotanyAPI.registerManaDimensionRecipe(new ItemStack(Items.field_190930_cZ), new ItemStack(Items.field_151125_bZ), ModManaDimensionRecipe.tier3);
        ModManaDimensionRecipe.chorusRecipe = ExtraBotanyAPI.registerManaDimensionRecipe(new ItemStack(Items.field_185161_cS), new ItemStack(Items.field_151034_e), ModManaDimensionRecipe.tier1);
        ModManaDimensionRecipe.endStoneRecipe = ExtraBotanyAPI.registerManaDimensionRecipe(new ItemStack(Blocks.field_150377_bs), "stone", ModManaDimensionRecipe.tier1);
        ModManaDimensionRecipe.netherRackRecipe = ExtraBotanyAPI.registerManaDimensionRecipe(new ItemStack(Blocks.field_150424_aL), "cobblestone", ModManaDimensionRecipe.tier1);
        ModManaDimensionRecipe.soulSandRecipe = ExtraBotanyAPI.registerManaDimensionRecipe(new ItemStack(Blocks.field_150425_aM), "sand", ModManaDimensionRecipe.tier1);
        ModManaDimensionRecipe.quartzRecipe = ExtraBotanyAPI.registerManaDimensionRecipe(new ItemStack(Blocks.field_150449_bY), "oreIron", ModManaDimensionRecipe.tier1);
        ModManaDimensionRecipe.blazeRodRecipe = ExtraBotanyAPI.registerManaDimensionRecipe(new ItemStack(Items.field_151072_bj, 2), "rodBlaze", ModManaDimensionRecipe.tier3);
        ModManaDimensionRecipe.totemRecipe = ExtraBotanyAPI.registerManaDimensionRecipe(new ItemStack(Items.field_190929_cY), new ItemStack(Items.field_151156_bN), ModManaDimensionRecipe.tier4);
        ModManaDimensionRecipe.elytraRecipe = ExtraBotanyAPI.registerManaDimensionRecipe(new ItemStack(Items.field_185160_cR), new ItemStack(ModItems.flyingboat, 1, 1), ModManaDimensionRecipe.tier4);
    }
    
    static {
        ModManaDimensionRecipe.tier1 = 500;
        ModManaDimensionRecipe.tier3 = 20000;
        ModManaDimensionRecipe.tier4 = 50000;
    }
}
