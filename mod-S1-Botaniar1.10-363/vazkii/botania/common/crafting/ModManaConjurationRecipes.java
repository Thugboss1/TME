// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting;

import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import java.util.List;
import vazkii.botania.api.recipe.RecipeManaInfusion;

public class ModManaConjurationRecipes
{
    public static RecipeManaInfusion redstoneRecipe;
    public static RecipeManaInfusion glowstoneRecipe;
    public static RecipeManaInfusion quartzRecipe;
    public static RecipeManaInfusion coalRecipe;
    public static RecipeManaInfusion snowballRecipe;
    public static RecipeManaInfusion netherrackRecipe;
    public static RecipeManaInfusion soulSandRecipe;
    public static RecipeManaInfusion gravelRecipe;
    public static List<RecipeManaInfusion> leavesRecipes;
    public static RecipeManaInfusion grassRecipe;
    
    public static void init() {
        ModManaConjurationRecipes.redstoneRecipe = BotaniaAPI.registerManaConjurationRecipe(new ItemStack(Items.field_151137_ax, 2), new ItemStack(Items.field_151137_ax), 5000);
        ModManaConjurationRecipes.glowstoneRecipe = BotaniaAPI.registerManaConjurationRecipe(new ItemStack(Items.field_151114_aO, 2), new ItemStack(Items.field_151114_aO), 5000);
        ModManaConjurationRecipes.quartzRecipe = BotaniaAPI.registerManaConjurationRecipe(new ItemStack(Items.field_151128_bU, 2), new ItemStack(Items.field_151128_bU), 2500);
        ModManaConjurationRecipes.coalRecipe = BotaniaAPI.registerManaConjurationRecipe(new ItemStack(Items.field_151044_h, 2), new ItemStack(Items.field_151044_h), 2100);
        ModManaConjurationRecipes.snowballRecipe = BotaniaAPI.registerManaConjurationRecipe(new ItemStack(Items.field_151126_ay, 2), new ItemStack(Items.field_151126_ay), 200);
        ModManaConjurationRecipes.netherrackRecipe = BotaniaAPI.registerManaConjurationRecipe(new ItemStack(Blocks.field_150424_aL, 2), new ItemStack(Blocks.field_150424_aL), 200);
        ModManaConjurationRecipes.soulSandRecipe = BotaniaAPI.registerManaConjurationRecipe(new ItemStack(Blocks.field_150425_aM, 2), new ItemStack(Blocks.field_150425_aM), 1500);
        ModManaConjurationRecipes.gravelRecipe = BotaniaAPI.registerManaConjurationRecipe(new ItemStack(Block.func_149684_b("gravel"), 2), new ItemStack(Block.func_149684_b("gravel")), 720);
        ModManaConjurationRecipes.leavesRecipes = new ArrayList<RecipeManaInfusion>();
        for (int i = 0; i < 4; ++i) {
            ModManaConjurationRecipes.leavesRecipes.add(BotaniaAPI.registerManaConjurationRecipe(new ItemStack((Block)Blocks.field_150362_t, 2, i), new ItemStack((Block)Blocks.field_150362_t, 1, i), 2000));
        }
        for (int i = 0; i < 2; ++i) {
            ModManaConjurationRecipes.leavesRecipes.add(BotaniaAPI.registerManaConjurationRecipe(new ItemStack((Block)Blocks.field_150361_u, 2, i), new ItemStack((Block)Blocks.field_150361_u, 1, i), 2000));
        }
        ModManaConjurationRecipes.grassRecipe = BotaniaAPI.registerManaConjurationRecipe(new ItemStack((Block)Blocks.field_150329_H, 2, 1), new ItemStack((Block)Blocks.field_150329_H, 1, 1), 800);
    }
}
