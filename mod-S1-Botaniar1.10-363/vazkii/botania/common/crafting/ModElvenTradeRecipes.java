// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import vazkii.botania.common.item.ModItems;
import java.util.ArrayList;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.block.ModBlocks;
import java.util.List;
import vazkii.botania.api.recipe.RecipeElvenTrade;

public class ModElvenTradeRecipes
{
    public static RecipeElvenTrade dreamwoodRecipe;
    public static List<RecipeElvenTrade> elementiumRecipes;
    public static RecipeElvenTrade pixieDustRecipe;
    public static List<RecipeElvenTrade> dragonstoneRecipes;
    public static RecipeElvenTrade elvenQuartzRecipe;
    public static RecipeElvenTrade alfglassRecipe;
    
    public static void init() {
        ModElvenTradeRecipes.dreamwoodRecipe = BotaniaAPI.registerElvenTradeRecipe(new ItemStack(ModBlocks.dreamwood), "livingwood");
        (ModElvenTradeRecipes.elementiumRecipes = new ArrayList<RecipeElvenTrade>()).add(BotaniaAPI.registerElvenTradeRecipe(new ItemStack(ModItems.manaResource, 1, 7), "ingotManasteel", "ingotManasteel"));
        ModElvenTradeRecipes.elementiumRecipes.add(BotaniaAPI.registerElvenTradeRecipe(new ItemStack(ModBlocks.storage, 1, 2), new ItemStack(ModBlocks.storage), new ItemStack(ModBlocks.storage)));
        ModElvenTradeRecipes.pixieDustRecipe = BotaniaAPI.registerElvenTradeRecipe(new ItemStack(ModItems.manaResource, 1, 8), "manaPearl");
        (ModElvenTradeRecipes.dragonstoneRecipes = new ArrayList<RecipeElvenTrade>()).add(BotaniaAPI.registerElvenTradeRecipe(new ItemStack(ModItems.manaResource, 1, 9), "manaDiamond"));
        ModElvenTradeRecipes.dragonstoneRecipes.add(BotaniaAPI.registerElvenTradeRecipe(new ItemStack(ModBlocks.storage, 1, 4), new ItemStack(ModBlocks.storage, 1, 3)));
        ModElvenTradeRecipes.elvenQuartzRecipe = BotaniaAPI.registerElvenTradeRecipe(new ItemStack(ModItems.quartz, 1, 5), new ItemStack(Items.field_151128_bU));
        ModElvenTradeRecipes.alfglassRecipe = BotaniaAPI.registerElvenTradeRecipe(new ItemStack(ModBlocks.elfGlass), new ItemStack(ModBlocks.manaGlass));
        BotaniaAPI.registerElvenTradeRecipe(new ItemStack(Items.field_151042_j), new ItemStack(Items.field_151042_j));
        BotaniaAPI.registerElvenTradeRecipe(new ItemStack(Blocks.field_150339_S), new ItemStack(Blocks.field_150339_S));
        BotaniaAPI.registerElvenTradeRecipe(new ItemStack(Items.field_151079_bi), new ItemStack(Items.field_151079_bi));
        BotaniaAPI.registerElvenTradeRecipe(new ItemStack(Items.field_151045_i), new ItemStack(Items.field_151045_i));
        BotaniaAPI.registerElvenTradeRecipe(new ItemStack(Blocks.field_150484_ah), new ItemStack(Blocks.field_150484_ah));
    }
}
