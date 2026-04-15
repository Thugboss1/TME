// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting;

import net.minecraft.init.Blocks;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.block.ModBlocks;

public final class ModPureDaisyRecipes
{
    public static void init() {
        BotaniaAPI.registerPureDaisyRecipe("stone", ModBlocks.livingrock.func_176223_P());
        BotaniaAPI.registerPureDaisyRecipe("logWood", ModBlocks.livingwood.func_176223_P());
        BotaniaAPI.registerPureDaisyRecipe("netherrack", Blocks.field_150347_e.func_176223_P());
        BotaniaAPI.registerPureDaisyRecipe("soulSand", Blocks.field_150354_m.func_176223_P());
        BotaniaAPI.registerPureDaisyRecipe("ice", Blocks.field_150403_cj.func_176223_P());
        BotaniaAPI.registerPureDaisyRecipe("blockBlaze", Blocks.field_150343_Z.func_176223_P());
        BotaniaAPI.registerPureDaisyRecipe(Blocks.field_150355_j, Blocks.field_150433_aE.func_176223_P());
    }
}
