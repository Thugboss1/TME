// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.init;

import net.minecraft.block.Block;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.lib.LibOreDict;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.recipe.RecipeRuneAltar;

public class AltarRecipesBA
{
    public static RecipeRuneAltar rune_tp;
    public static RecipeRuneAltar rune_energy;
    public static RecipeRuneAltar mana_tesseract;
    
    public static void init() {
        AltarRecipesBA.rune_tp = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ItemsBA.RUNE_TP), 18000, new Object[] { LibOreDict.RUNE[8], "enderpearl", "manaDiamond", "manaDiamond" });
        AltarRecipesBA.rune_energy = BotaniaAPI.registerRuneAltarRecipe(new ItemStack(ItemsBA.RUNE_ENERGY), 18000, new Object[] { LibOreDict.RUNE[1], LibOreDict.RUNE[3], "manaDiamond", "manaDiamond", "dustRedstone", "dustRedstone" });
        AltarRecipesBA.mana_tesseract = BotaniaAPI.registerRuneAltarRecipe(new ItemStack((Block)BlocksBA.MANA_TESSERACT), 50000, new Object[] { new ItemStack(ItemsBA.RUNE_TP), new ItemStack((Block)BlocksBA.DREAMROCK), "ingotTerrasteel", "bRedString" });
    }
}
