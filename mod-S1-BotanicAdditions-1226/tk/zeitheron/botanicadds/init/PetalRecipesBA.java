// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.init;

import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import vazkii.botania.api.BotaniaAPI;
import java.util.Arrays;
import vazkii.botania.common.crafting.ModPetalRecipes;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import vazkii.botania.api.recipe.RecipePetals;

public class PetalRecipesBA
{
    public static RecipePetals wither_flower;
    public static RecipePetals rain_flower;
    public static RecipePetals snow_flower;
    public static RecipePetals lightning_flower;
    
    public static void init() {
        final ItemStack stack = new ItemStack(Items.field_151144_bL, 1, 3);
        ItemNBTHelper.setString(stack, "SkullOwner", "Zeitheron");
        final Object[] inputs = new Object[16];
        Arrays.fill(inputs, ModPetalRecipes.lightBlue);
        BotaniaAPI.registerPetalRecipe(stack, inputs);
        PetalRecipesBA.wither_flower = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("ba_wither_flower"), new Object[] { ModPetalRecipes.black, ModPetalRecipes.black, ModPetalRecipes.black, ModPetalRecipes.black, ModPetalRecipes.gray, ModPetalRecipes.gray, ModPetalRecipes.gray, ModPetalRecipes.gray, new ItemStack(Items.field_151144_bL, 1, 1), new ItemStack(ModItems.manaResource, 1, 6), new ItemStack(ModItems.rune, 1, 10), new ItemStack(ModItems.rune, 1, 13) });
        PetalRecipesBA.rain_flower = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("ba_rain_flower"), new Object[] { ModPetalRecipes.blue, ModPetalRecipes.blue, ModPetalRecipes.blue, ModPetalRecipes.blue, ModPetalRecipes.lightBlue, ModPetalRecipes.lightBlue, ModPetalRecipes.yellow });
        PetalRecipesBA.snow_flower = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("ba_snow_flower"), new Object[] { ModPetalRecipes.lightBlue, ModPetalRecipes.lightBlue, ModPetalRecipes.lightBlue, ModPetalRecipes.lightBlue, ModPetalRecipes.white, ModPetalRecipes.white, ModPetalRecipes.white });
        PetalRecipesBA.lightning_flower = BotaniaAPI.registerPetalRecipe(ItemBlockSpecialFlower.ofType("ba_lightning_flower"), new Object[] { ModPetalRecipes.lightBlue, ModPetalRecipes.lightBlue, ModPetalRecipes.lightBlue, ModPetalRecipes.lightBlue, ModPetalRecipes.blue, new ItemStack(ItemsBA.RUNE_ENERGY) });
    }
}
